package org.jamel.map.dto;

public class GeoJsonRequest {
    private String geojson;
    private String title;

    public GeoJsonRequest() {}

    public GeoJsonRequest(String geojson, String title) {
        this.geojson = geojson;
        this.title = title;
    }

    public String getGeojson() { return geojson; }
    public void setGeojson(String geojson) { this.geojson = geojson; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
}
