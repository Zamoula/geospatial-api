package org.jamel.roads.repositories;

import org.jamel.roads.entities.Road;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoadRepository extends JpaRepository<Road, Long> {

    @Query(value = """
    select * from test
    where ST_Intersects(
    wkb_geometry,
    ST_MakeEnvelope(:minLon, :minLat, :maxLon, :maxLat, 4326)
    )
    """, nativeQuery = true)
    List<Road> findRoadsWithinBoundingBox(
            @Param("minLon") double minLon, @Param("maxLon") double maxLon,
            @Param("minLat") double minLat, @Param("maxLat") double maxLat
    );

    @Query(value = """
        SELECT
            r.ogc_fid,
            r.name,
            r.highway,
            ST_AsText(r.wkb_geometry) AS wkb_geometry,
            dj.cost,
            dj.agg_cost
        FROM pgr_Dijkstra(
            'SELECT ogc_fid AS id, source, target, cost FROM test',
            (SELECT source FROM test
             ORDER BY ST_Distance(wkb_geometry, ST_SetSRID(ST_MakePoint(:startLon, :startLat), 4326))
             LIMIT 1),
            (SELECT target FROM test
             ORDER BY ST_Distance(wkb_geometry, ST_SetSRID(ST_MakePoint(:endLon, :endLat), 4326))
             LIMIT 1),
            directed := false
        ) AS dj
        JOIN test r ON dj.edge = r.ogc_fid
        """, nativeQuery = true)
    List<Object[]> findShortestPath(
            @Param("startLon") double startLon,
            @Param("startLat") double startLat,
            @Param("endLon") double endLon,
            @Param("endLat") double endLat
    );

    @Query(value = """
        WITH
        start_node AS (
            SELECT source AS node_id
            FROM test
            ORDER BY ST_Distance(
                wkb_geometry,
                ST_SetSRID(ST_MakePoint(:startLng, :startLat), 4326)
            )
            LIMIT 1
        ),
        end_node AS (
            SELECT source AS node_id
            FROM test
            WHERE source != (SELECT node_id FROM start_node)
            ORDER BY ST_Distance(
                wkb_geometry,
                ST_SetSRID(ST_MakePoint(:endLng, :endLat), 4326)
            )
            LIMIT 1
        ),
        path AS (
            SELECT COUNT(*) AS edge_count
            FROM pgr_Dijkstra(
                'SELECT ogc_fid AS id, source, target, cost FROM test',
                (SELECT node_id FROM start_node),
                (SELECT node_id FROM end_node),
                directed := false
            )
            WHERE edge != -1
        )
        SELECT
            (SELECT node_id FROM start_node)    AS start_node,
            (SELECT node_id FROM end_node)      AS end_node,
            CASE WHEN (SELECT edge_count FROM path) > 0 THEN true ELSE false END AS is_reachable,
            CASE WHEN (SELECT edge_count FROM path) > 0
                THEN 'Path exists between the two points'
                ELSE 'No path found - points are disconnected'
            END AS message,
            (SELECT edge_count FROM path)       AS edge_count
        """, nativeQuery = true)
    List<Object[]> checkReachabilityDijkstra(
            @Param("startLng") Double startLng,
            @Param("startLat") Double startLat,
            @Param("endLng") Double endLng,
            @Param("endLat") Double endLat
    );

    @Query(value = """
        WITH
        components AS (
            SELECT node, component
            FROM pgr_connectedComponents(
                'SELECT ogc_fid AS id, source, target, cost FROM test'
            )
        ),
        start_node AS (
            SELECT source AS node_id
            FROM test
            ORDER BY ST_Distance(
                wkb_geometry,
                ST_SetSRID(ST_MakePoint(:startLng, :startLat), 4326)
            )
            LIMIT 1
        ),
        end_node AS (
            SELECT source AS node_id
            FROM test
            WHERE source != (SELECT node_id FROM start_node)
            ORDER BY ST_Distance(
                wkb_geometry,
                ST_SetSRID(ST_MakePoint(:endLng, :endLat), 4326)
            )
            LIMIT 1
        )
        SELECT
            s.node_id                               AS start_node,
            e.node_id                               AS end_node,
            cs.component                            AS start_component,
            ce.component                            AS end_component,
            (cs.component = ce.component)           AS is_reachable,
            CASE
                WHEN cs.component = ce.component
                THEN 'Points are in the same network component'
                ELSE 'Points are in different network components'
            END                                     AS message
        FROM start_node s
        JOIN end_node e ON true
        JOIN components cs ON cs.node = s.node_id
        JOIN components ce ON ce.node = e.node_id
        """, nativeQuery = true)
    List<Object[]> checkReachabilityComponents(
            @Param("startLng") Double startLng,
            @Param("startLat") Double startLat,
            @Param("endLng") Double endLng,
            @Param("endLat") Double endLat
    );
}