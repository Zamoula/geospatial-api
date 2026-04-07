package org.jamel.roads.controllers;

import org.jamel.roads.dtos.*;
import org.jamel.roads.services.IntersectionService;
import org.jamel.roads.services.ReachabilityService;
import org.jamel.roads.services.RoadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v0/roads")
public class RoadController {

    @Autowired
    private RoadService roadService;

    @Autowired
    private IntersectionService intersectionService;

    @Autowired
    private ReachabilityService reachabilityService;

    @GetMapping("/bbox")
    public ResponseEntity<List<RoadResponse>> getRoadsInBboxGet(
            @RequestParam double minLon,
            @RequestParam double minLat,
            @RequestParam double maxLon,
            @RequestParam double maxLat) {

        BoundingBoxRequest bbox = new BoundingBoxRequest();
        bbox.setMinLon(minLon);
        bbox.setMinLat(minLat);
        bbox.setMaxLon(maxLon);
        bbox.setMaxLat(maxLat);

        return ResponseEntity.ok(roadService.getRoadsWithinBBox(bbox));
    }

    @GetMapping("/shortestpath")
    public ResponseEntity<List<ShortestPathResult>> getShortestPath(
            @RequestParam double startLon,
            @RequestParam double startLat,
            @RequestParam double endLon,
            @RequestParam double endLat
    ) {
        return ResponseEntity.ok(roadService.getShortestPath(startLon, startLat, endLon, endLat));
    }

    @GetMapping("/intersection/bounding-box")
    public ResponseEntity<List<IntersectionDTO>> getIntersections(
            @RequestParam double minLon,
            @RequestParam double minLat,
            @RequestParam double maxLon,
            @RequestParam double maxLat) {

        List<IntersectionDTO> intersections = intersectionService
                .getIntersectionsInBoundingBox(minLon, minLat, maxLon, maxLat);

        return ResponseEntity.ok(intersections);
    }

    // Dijkstra approach
    @GetMapping("/dijkstra")
    public ResponseEntity<ReachabilityDTO> checkDijkstra(
            @RequestParam Double startLon,
            @RequestParam Double startLat,
            @RequestParam Double endLon,
            @RequestParam Double endLat) {

        return ResponseEntity.ok(
                reachabilityService.checkReachabilityDijkstra(
                        startLon, startLat, endLon, endLat)
        );
    }

    // Connected components approach
    @GetMapping("/components")
    public ResponseEntity<ReachabilityDTO> checkComponents(
            @RequestParam Double startLon,
            @RequestParam Double startLat,
            @RequestParam Double endLon,
            @RequestParam Double endLat) {

        return ResponseEntity.ok(
                reachabilityService.checkReachabilityComponents(
                        startLon, startLat, endLon, endLat)
        );
    }

    // Both approaches combined
    @GetMapping("/distance")
    public ResponseEntity<Map<String, Object>> checkBoth(
            @RequestParam Double startLon,
            @RequestParam Double startLat,
            @RequestParam Double endLon,
            @RequestParam Double endLat) {

        return ResponseEntity.ok(
                reachabilityService.checkReachabilityBoth(
                        startLon, startLat, endLon, endLat)
        );
    }
}
