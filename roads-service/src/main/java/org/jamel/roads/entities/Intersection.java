package org.jamel.roads.entities;

import jakarta.persistence.*;
import lombok.Data;
import org.locationtech.jts.geom.Point;

@Entity
@Table(name = "test_vertices_pgr")
@Data
public class Intersection {

    @Id
    private Long id;

    private int cnt;

    private int chk;

    private int ein;

    private int eout;

    @Column(name = "the_geom", columnDefinition = "geometry(Point, 4326)")
    private Point theGeom;

    // Not mapped - from query
    @Transient
    private Double longitude;

    @Transient
    private Double latitude;

    @Transient
    private Long connectedRoads;
}
