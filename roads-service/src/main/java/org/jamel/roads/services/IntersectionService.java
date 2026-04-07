package org.jamel.roads.services;

import org.jamel.roads.dtos.IntersectionDTO;
import org.jamel.roads.repositories.IntersectionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class IntersectionService {

    @Autowired
    private IntersectionRepository intersectionRepository;

    @Cacheable(value = "intersectionsBBox", key = "#minLng + '_' + #minLat + '_' + #maxLng + '_' + #maxLat")
    public List<IntersectionDTO> getIntersectionsInBoundingBox(
            double minLng, double minLat,
            double maxLng, double maxLat) {

        List<Object[]> results = intersectionRepository
                .findIntersectionsInBoundingBox(minLng, minLat, maxLng, maxLat);

        return results.stream().map(row -> new IntersectionDTO(
                ((Number) row[0]).longValue(),    // id
                ((Number) row[2]).doubleValue(),  // longitude
                ((Number) row[3]).doubleValue(),  // latitude
                ((Number) row[4]).longValue()     // connected_roads
        )).collect(Collectors.toList());
    }
}
