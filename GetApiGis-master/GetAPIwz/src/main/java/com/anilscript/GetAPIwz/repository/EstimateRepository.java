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
                                              FROM mpwz.mpsubstation s
                                              JOIN mpwz.estimate_details_list e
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
                                              FROM mpwz.estimate_details_list e
                                              JOIN electric.support_structure s
                                                   ON s.pole_code = e.structure_code
                                              WHERE e.estimateno = ?

        """;
        return jdbcTemplateObject.queryForList(sql, estimateno, estimateno);
    }

    public List<Map<String, Object>> reportEstimateUpdatedCircle() {

        String sql = """
           SELECT DISTINCT
                                                                   s.circlename as circle_name, d.structure_type, COUNT(d.circle_code)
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
                                                                   FROM mpwz.sub_station_master s
                                                                   JOIN mpwz.estimate_details_list e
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
                                                                   FROM mpwz.estimate_details_list e
                                                                   JOIN electric.support_structure s
                                                                        ON s.pole_code = e.structure_code) d
                                                                   ON s.circlecode = d.circle_code
                                                                   GROUP BY s.circlename, d.structure_type;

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
               FROM mpwz.mpsubstation s
               JOIN mpwz.estimate_details_list e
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
               FROM mpwz.estimate_details_list e
               JOIN electric.support_structure s
                    ON s.pole_code = e.structure_code) d
               ON s.division_code = d.division_code
               GROUP BY s.circle_name, s.division_name, d.structure_type
        order BY s.circle_name, s.division_name, d.structure_type;

        """;
    return jdbcTemplateObject.queryForList(sql);
  }

    public List<Map<String, Object>> reportEstimateUpdatedList() {
        String sql = """
           
                -- New Query
                -- 11kv pole list
                select distinct lm.region_name,
                		lm.circle_name,
                		lm.circle_code,
                		lm.division_name,
                		lm.division_code,
                		lm.zone_name,
                		lm.location_code,
                		ss.feeder_code,
                		ed.structure_code,
                		ed.structure_type,
                		ed.estimateno
                from
                	mpwz.location_master lm
                	inner join electric.feeder_master fm on lm.location_code = fm.code_of_distribution_center
                	inner join electric.support_structure ss on fm.code_of_11_kv_feeder = ss.feeder_code
                	inner join mpwz.estimate_details_list ed on ss.pole_code = ed.structure_code
                union
                -- 33kv pole list
                select distinct lm.region_name,
                		lm.circle_name,
                		lm.circle_code,
                		lm.division_name,
                		lm.division_code,
                		lm.zone_name,
                		lm.location_code,
                		ss.feeder_code,
                		ed.structure_code,
                		ed.structure_type,
                		ed.estimateno		
                from
                	mpwz.location_master lm
                	inner join electric.feeder_master fm on lm.location_code = fm.code_of_distribution_center
                	inner join electric.support_structure ss on fm.code_of_33_kv_feeder = ss.feeder_code
                	inner join mpwz.estimate_details_list ed on ss.pole_code = ed.structure_code
                union
                -- lv kv pole list
                select distinct lm.region_name,
                		lm.circle_name,
                		lm.circle_code,
                		lm.division_name,
                		lm.division_code,
                		lm.zone_name,
                		lm.location_code,
                		ss.feeder_code,
                		ed.structure_code,
                		ed.structure_type,
                		ed.estimateno		

                	from
                	mpwz.location_master lm
                	inner join electric.feeder_master fm on lm.location_code = fm.code_of_distribution_center
                	inner join electric.support_structure ss on fm.code_of_lt_kv_feeder = ss.feeder_code
                	inner join mpwz.estimate_details_list ed on ss.pole_code = ed.structure_code
                union
                -- substation list
                select distinct lm.region_name,
                		lm.circle_name,
                		lm.circle_code,
                		lm.division_name,
                		lm.division_code,
                		lm.zone_name,
                		lm.location_code,
                		'' as feeder_code,
                		ed.structure_code,
                		ed.structure_type,
                		ed.estimateno		

                from
                	mpwz.location_master lm
                	inner join mpwz.mpsubstation mpss on lm.location_code = mpss.dc_code
                	inner join mpwz.estimate_details_list ed on  mpss.sub_station_code = ed.structure_code
                	
                	-- group by lm.region_name, lm.circle_name, lm.division_name, lm.zone_name
                	-- order by lm.region_name, lm.circle_name, lm.division_name, lm.zone_name;
        """;
        return jdbcTemplateObject.queryForList(sql);
    }
}
