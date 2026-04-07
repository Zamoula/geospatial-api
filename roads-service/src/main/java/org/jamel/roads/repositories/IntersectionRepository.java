package org.jamel.roads.repositories;

import org.jamel.roads.entities.Intersection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IntersectionRepository extends JpaRepository<Intersection, Long> {

    @Query(value = """
        SELECT 
            v.id,
            v.the_geom,
            ST_X(v.the_geom) AS longitude,
            ST_Y(v.the_geom) AS latitude,
            COUNT(e.ogc_fid) AS connected_roads
        FROM test_vertices_pgr v
        JOIN test e 
            ON v.id = e.source OR v.id = e.target
        WHERE v.the_geom && ST_MakeEnvelope(
            :minLng, :minLat, :maxLng, :maxLat, 4326
        )
        GROUP BY v.id, v.the_geom
        HAVING COUNT(e.ogc_fid) >= 3
        ORDER BY connected_roads DESC
        """, nativeQuery = true)
    List<Object[]> findIntersectionsInBoundingBox(
            @Param("minLng") double minLng,
            @Param("minLat") double minLat,
            @Param("maxLng") double maxLng,
            @Param("maxLat") double maxLat
    );
}
