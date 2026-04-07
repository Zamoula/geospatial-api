package org.jamel.map.controllers;

import org.jamel.map.dto.GeoJsonRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class MapController {

    /**
     * GET /map → shows the upload/input form
     */
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("geoJsonRequest", new GeoJsonRequest());
        return "index";
    }

    /**
     * POST /map → receives GeoJSON, passes it to the map view
     */
    @PostMapping("/map")
    public String renderMap(@ModelAttribute GeoJsonRequest geoJsonRequest, Model model) {
        String geojson = geoJsonRequest.getGeojson();
        String title = geoJsonRequest.getTitle();

        if (title == null || title.isBlank()) {
            title = "GeoJSON Map";
        }

        model.addAttribute("geojson", geojson);
        model.addAttribute("title", title);
        return "map";
    }

    /**
     * GET /map?data=... → accepts GeoJSON as a query param (useful for API/redirect use cases)
     */
    @GetMapping("/map")
    public String renderMapGet(
            @RequestParam(value = "data", required = false) String data,
            @RequestParam(value = "title", defaultValue = "GeoJSON Map") String title,
            Model model) {

        if (data == null || data.isBlank()) {
            return "redirect:/";
        }

        model.addAttribute("geojson", data);
        model.addAttribute("title", title);
        return "map";
    }

    /**
     * POST /api/map → REST endpoint: returns map HTML fragment or redirect URL
     */
    @ResponseBody
    @PostMapping("/api/validate-geojson")
    public String validateGeoJson(@RequestBody String geojson) {
        try {
            // Basic structural validation
            String trimmed = geojson.trim();
            if (!trimmed.startsWith("{") && !trimmed.startsWith("[")) {
                return "{\"valid\": false, \"message\": \"Not a valid JSON object\"}";
            }
            if (!trimmed.contains("\"type\"")) {
                return "{\"valid\": false, \"message\": \"Missing 'type' field\"}";
            }
            return "{\"valid\": true, \"message\": \"GeoJSON looks valid\"}";
        } catch (Exception e) {
            return "{\"valid\": false, \"message\": \"" + e.getMessage() + "\"}";
        }
    }
}
