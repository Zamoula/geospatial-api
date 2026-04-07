package org.jamel.roads.dtos;

import lombok.Data;

@Data
public class BoundingBoxRequest {

    private Double minLon;   // West

    private Double minLat;   // South

    private Double maxLon;   // East

    private Double maxLat;   // North

    public Double getMinLon() { return minLon; }
    public void setMinLon(Double minLon) { this.minLon = minLon; }

    public Double getMinLat() { return minLat; }
    public void setMinLat(Double minLat) { this.minLat = minLat; }

    public Double getMaxLon() { return maxLon; }
    public void setMaxLon(Double maxLon) { this.maxLon = maxLon; }

    public Double getMaxLat() { return maxLat; }
    public void setMaxLat(Double maxLat) { this.maxLat = maxLat; }

}
