package org.jamel.roads.dtos;

import lombok.Data;
import org.jamel.roads.entities.Road;

@Data
public class RoadResponse {

    private Integer id;
    private String geom;

    public static RoadResponse from(Road road) {
        RoadResponse dto = new RoadResponse();
        dto.setId(road.getId());
        dto.setGeom(road.getWkbGeometry() != null ? road.getWkbGeometry().toText() : null);
        return dto;
    }
}
