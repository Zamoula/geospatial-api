package org.jamel.roads.dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ShortestPathResult {
    private Integer ogcFid;
    private String name;
    private String highway;
    private Object wkbGeometry;
    private Double cost;
    private Double aggCost;
}
