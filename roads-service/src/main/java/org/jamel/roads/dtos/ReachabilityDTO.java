package org.jamel.roads.dtos;

import lombok.Data;

@Data
public class ReachabilityDTO {
    private Long startNode;
    private Long endNode;
    private Boolean isReachable;
    private String message;

    // for Dijkstra approach
    private Integer pathEdgeCount;

    public ReachabilityDTO(Long startNode, Long endNode,
                           Boolean isReachable, String message) {
        this.startNode = startNode;
        this.endNode = endNode;
        this.isReachable = isReachable;
        this.message = message;
    }

    public ReachabilityDTO(Long startNode, Long endNode, Boolean isReachable,
                           String message, Integer pathEdgeCount) {
        this.startNode = startNode;
        this.endNode = endNode;
        this.isReachable = isReachable;
        this.message = message;
        this.pathEdgeCount = pathEdgeCount;
    }
}
