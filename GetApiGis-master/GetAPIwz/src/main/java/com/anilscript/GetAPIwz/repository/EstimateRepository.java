package com.anilscript.GetAPIwz.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public class EstimateRepository {

    @Autowired
    private JdbcTemplate jdbcTemplateObject;


    public List<Map<String, Object>> getDataEstimate(String estimateno) {
        String sql = """
                                       SELECT DISTINCT
                                                  s.circle_name,
                                                  s.circle_code,
                                                  s.division_name,
                                                  s.sub_station_code,
                                                  e.estimateno,
                                                  e.structure_code,
                                                  e.structure_type,
                                                  s.latitude::numeric,
                                                  s.longitude::numeric
                                              FROM electric.sub_station_master s
                                              JOIN electric.estimate_details_list e
                                                   ON s.sub_station_code = e.structure_code
                                              WHERE e.estimateno = ?

                                              UNION ALL

                                              SELECT DISTINCT
                                                  s.circle_name,
                                                 s.circle_id,
                                                  s.division_name,
                                                  s.sub_station_code,
                                                  e.estimateno,
                                                  e.structure_code,
                                                  e.structure_type,
                                                (wkb_geometry_json::json -> 'coordinates' ->> 1)::double precision AS latitude,
                                                (wkb_geometry_json::json -> 'coordinates' ->> 0)::double precision AS longitude
                                              FROM electric.estimate_details_list e
                                              JOIN electric.support_structure s
                                                   ON s.pole_code = e.structure_code
                                              WHERE e.estimateno = ?

        """;
        return jdbcTemplateObject.queryForList(sql, estimateno, estimateno);
    }

    public List<Map<String, Object>> reportEstimateUpdatedCircle() {

        String sql = """
           SELECT DISTINCT
            s.circle_name, d.structure_type, COUNT(d.circle_code)
            FROM auth.circle_master s
            JOIN (SELECT DISTINCT
                s.circle_name,
                s.circle_code,
                s.division_name,
                s.sub_station_code,
                e.estimateno,
                e.structure_code,
                e.structure_type,
                s.latitude::numeric,
                s.longitude::numeric
            FROM electric.sub_station_master s
            JOIN electric.estimate_details_list e
                 ON s.sub_station_code = e.structure_code

            UNION ALL

            SELECT DISTINCT
                s.circle_name,
                 s.circle_id,
                s.division_name,
                s.sub_station_code,
                e.estimateno,
                e.structure_code,
                e.structure_type,
                s.latitude,
                s.longitude
            FROM electric.estimate_details_list e
            JOIN electric.support_structure s
                 ON s.pole_code = e.structure_code) d
            ON s.circle_code = d.circle_code
            GROUP BY s.circle_name, d.structure_type;

        """;
        return jdbcTemplateObject.queryForList(sql);
    }

  public List<Map<String, Object>> reportEstimateUpdatedDivision() {

    String sql = """
           SELECT DISTINCT
               s.circle_name, s.division_name, d.structure_type, COUNT(d.circle_code)
               FROM public.location_master s
               JOIN (SELECT DISTINCT
                   s.circle_name,
                   s.circle_code,
                   s.division_name,
            s.division_code,
                   s.sub_station_code,
                   e.estimateno,
                   e.structure_code,
                   e.structure_type
               FROM auth.mpsubstation s
               JOIN electric.estimate_details_list e
                    ON s.sub_station_code = e.structure_code

               UNION ALL

               SELECT DISTINCT
                   s.circle_name,
                    s.circle_id as circle_code,
                   s.division_name,
            s.division_id as division_code,
                   s.sub_station_code,
                   e.estimateno,
                   e.structure_code,
                   e.structure_type
               FROM electric.estimate_details_list e
               JOIN electric.support_structure s
                    ON s.pole_code = e.structure_code) d
               ON s.division_code = d.division_code
               GROUP BY s.circle_name, s.division_name, d.structure_type
        order BY s.circle_name, s.division_name, d.structure_type;

        """;
    return jdbcTemplateObject.queryForList(sql);
  }
}
//String sql = """
// SELECT DISTINCT
//                                            s.circle_name,
//                                            s.division_name,
//                                            s.sub_station_code,
//                                            e.estimateno,
//                                            e.structure_code,
//                                            e.structure_type,
//                                            s.latitude::numeric,
//                                            s.longitude::numeric
//                                        FROM electric.sub_station_master s
//                                        JOIN electric.estimate_details_list e
//                                             ON s.sub_station_code = e.structure_code
//                                        WHERE e.estimateno = ?
//
//                                        UNION ALL
//
//                                        SELECT DISTINCT
//                                            s.circle_name,
//                                            s.division_name,
//                                            s.sub_station_code,
//                                            e.estimateno,
//                                            e.structure_code,
//                                            e.structure_type,
//                                            s.latitude,
//                                            s.longitude
//                                        FROM electric.estimate_details_list e
//                                        JOIN electric.support_structure s
//                                             ON s.pole_code = e.structure_code
//                                        WHERE e.estimateno = ?
//
//        """;
