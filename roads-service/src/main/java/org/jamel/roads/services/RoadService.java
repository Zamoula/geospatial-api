package org.jamel.roads.services;

import lombok.RequiredArgsConstructor;
import org.jamel.roads.dtos.*;
import org.jamel.roads.entities.Road;
import org.jamel.roads.repositories.RoadRepository;
import org.locationtech.jts.io.WKTWriter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RoadService {

    @Autowired
    RoadRepository roadRepository;

    @Cacheable(value = "roadsBBox", key = "#bbox.minLon + '_' + #bbox.minLat + '_' + #bbox.maxLon + '_' + #bbox.maxLat")
    public List<RoadResponse> getRoadsWithinBBox(BoundingBoxRequest bbox) {
        List<Road> roads = roadRepository.findRoadsWithinBoundingBox(
                bbox.getMinLon(),
                bbox.getMinLat(),
                bbox.getMaxLon(),
                bbox.getMaxLat()
            );

        return roads.stream()
                .map(RoadResponse::from)
                .collect(Collectors.toList());
    }

    public List<ShortestPathResult> getShortestPath(double startLon, double startLat,
                                                    double endLon, double endLat) {
        List<Object[]> rows = roadRepository.findShortestPath(startLon, startLat, endLon, endLat);

        return rows.stream().map(row -> new ShortestPathResult(
                (Integer) row[0],   // ogc_fid
                (String)  row[1],   // name
                (String)  row[2],   // highway
                row[3],             // wkb_geometry (as WKT string)
                (Double)  row[4],   // cost
                (Double)  row[5]    // agg_cost
        )).toList();
    }
}

