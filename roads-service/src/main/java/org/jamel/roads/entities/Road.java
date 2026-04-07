package org.jamel.roads.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.locationtech.jts.geom.Geometry;

@Getter
@Setter
@Entity
@Table(name = "test")
public class Road {
    @Id
    @ColumnDefault("nextval('tun_roads_ogc_fid_seq'")
    @Column(name = "ogc_fid", nullable = false)
    private Integer id;

    @Column(name = "name")
    private String name;

    @Column(name = "\"name:en\"")
    private String nameEn;

    @Column(name = "highway")
    private String highway;

    @Column(name = "surface")
    private String surface;

    @Column(name = "smoothness")
    private String smoothness;

    @Column(name = "width")
    private String width;

    @Column(name = "lanes")
    private String lanes;

    @Column(name = "oneway")
    private String oneway;

    @Column(name = "bridge")
    private String bridge;

    @Column(name = "layer")
    private String layer;

    @Column(name = "source", columnDefinition = "int4")
    private Long source;

    @Column(name = "\"name:ar\"")
    private String nameAr;

    @Column(name = "osm_id", columnDefinition = "int4")
    private Integer osmId;

    @Column(name = "osm_type")
    private String osmType;

    @Column(name = "target", columnDefinition = "int4")
    private Long target;

    @Column(name = "cost")
    private Double cost;

    @Column(name = "wkb_geometry", columnDefinition = "geometry")
    private Geometry wkbGeometry;
}