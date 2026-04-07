package org.jamel.roads.services;

import org.jamel.roads.dtos.ReachabilityDTO;
import org.jamel.roads.repositories.RoadRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ReachabilityService {

    @Autowired
    private RoadRepository roadRepository;

    // Helper to safely extract a single row
    private Object[] extractRow(Object raw) {
        if (raw instanceof Object[]) {
            Object first = ((Object[]) raw)[0];
            if (first instanceof Object[]) {
                return (Object[]) first; // unwrap double array
            }
            return (Object[]) raw;
        }
        throw new RuntimeException("Unexpected result type: " + raw.getClass());
    }

    // ─── Approach 1 : Dijkstra ────────────────────────────────────────────
    @Cacheable(value = "reachabilityDijkstra", key = "#startLng + '_' + #startLat + '_' + #endLng + '_' + #endLat")
    public ReachabilityDTO checkReachabilityDijkstra(
            Double startLng, Double startLat,
            Double endLng, Double endLat) {

        List<Object[]> results = roadRepository
                .checkReachabilityDijkstra(startLng, startLat, endLng, endLat);

        if (results == null || results.isEmpty()) {
            throw new RuntimeException("No reachability result returned");
        }

        Object[] row = results.get(0);  // 👈 get first row from list

        return new ReachabilityDTO(
                ((Number) row[0]).longValue(),      // start_node
                ((Number) row[1]).longValue(),      // end_node
                (Boolean) row[2],                   // is_reachable
                (String)  row[3],                   // message
                ((Number) row[4]).intValue()        // edge_count
        );
    }

    // ─── Approach 2 : Connected Components ───────────────────────────────
    @Cacheable(value = "reachabilityComponents", key = "#startLng + '_' + #startLat + '_' + #endLng + '_' + #endLat")
    public ReachabilityDTO checkReachabilityComponents(
            Double startLng, Double startLat,
            Double endLng, Double endLat) {

        List<Object[]> results = roadRepository
                .checkReachabilityComponents(startLng, startLat, endLng, endLat);

        if (results == null || results.isEmpty()) {
            throw new RuntimeException("No reachability result returned");
        }

        Object[] row = results.get(0);  // 👈 get first row from list

        return new ReachabilityDTO(
                ((Number) row[0]).longValue(),      // start_node
                ((Number) row[1]).longValue(),      // end_node
                (Boolean) row[4],                   // is_reachable
                (String)  row[5]                    // message
        );
    }

    // ─── Combined : use components first, then dijkstra if reachable ──────
    @Cacheable(value = "reachabilityBoth", key = "#startLng + '_' + #startLat + '_' + #endLng + '_' + #endLat")
    public Map<String, Object> checkReachabilityBoth(
            Double startLng, Double startLat,
            Double endLng, Double endLat) {

        Map<String, Object> result = new HashMap<>();

        ReachabilityDTO componentResult = checkReachabilityComponents(
                startLng, startLat, endLng, endLat);
        result.put("componentCheck", componentResult);

        if (componentResult.getIsReachable()) {
            ReachabilityDTO dijkstraResult = checkReachabilityDijkstra(
                    startLng, startLat, endLng, endLat);
            result.put("dijkstraCheck", dijkstraResult);
        } else {
            result.put("dijkstraCheck", "Skipped - points are disconnected");
        }

        return result;
    }
}
