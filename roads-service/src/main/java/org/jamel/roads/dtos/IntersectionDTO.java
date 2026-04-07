package org.jamel.roads.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class IntersectionDTO {
    private Long id;
    private Double longitude;
    private Double latitude;
    private Long connectedRoads;

}
