package com.anilscript.GetAPIwz.service;

import com.anilscript.GetAPIwz.dto.RawSummaryDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class EstimateSummaryService {
  @Autowired
  private JdbcTemplate jdbcTemplate;

  /**
   * Fetch raw summary from DB with optional filters
   */
  public List<RawSummaryDTO> getRawSummary(
    String circle,
    String division,
    String dc) {

    StringBuilder sql = new StringBuilder("""
            SELECT
                   c.circle_name,
                   d.division_name,
                   d.dc_name,
                   d.structure_type,
                d.structure_code,
                   COUNT(*) AS total_count
               FROM public.location_master c
               JOIN (

                   SELECT
                  s.circle_name,
                       s.circle_code,
                       s.division_name,
                   s.division_code,
                       s.dc_name,
                  s.dc_code,
                       e.structure_type,
                  e.structure_code
                   FROM auth.mpsubstation s
                   JOIN electric.estimate_details_list e
                       ON s.sub_station_code = e.structure_code

                   UNION ALL

                   SELECT
                  ss.circle_name,
                       ss.circle_id AS circle_code,
                       ss.division_name,
                  ss.division_id as division_code,
                       ss.subdivision_name as dc_name,
                  ss.subdivision_id as dc_code,
                       e.structure_type,
                  e.structure_code
                   FROM electric.estimate_details_list e
                   JOIN electric.support_structure ss
                       ON ss.pole_code = e.structure_code

               ) d ON  c.circle_code   = d.circle_code
            AND c.division_code = d.division_code
             WHERE 1=1
        """);

    List<Object> params = new ArrayList<>();

    if (circle != null && !circle.isBlank()) {
      sql.append(" AND c.circle_code = ? ");
      params.add(circle);
    }

    if (division != null && !division.isBlank()) {
      sql.append(" AND d.division_code = ? ");
      params.add(division);
    }

    if (dc != null && !dc.isBlank()) {
      sql.append(" AND d.location_code = ? ");
      params.add(dc);
    }

    sql.append("""
            GROUP BY
                c.circle_name,
                d.division_name,
                d.dc_name,
                d.structure_type,
                d.structure_code
            ORDER BY
                c.circle_name,
                d.division_name,
                d.dc_name,
                d.structure_type,
                d.structure_code
        """);

    System.out.println(sql);
    System.out.println(params.toString()+"/////");
    return jdbcTemplate.query(
      sql.toString(),
      params.toArray(),
      (rs, rowNum) -> new RawSummaryDTO(
        rs.getString("circle_name"),
        rs.getString("division_name"),
        rs.getString("dc_name"),
        rs.getString("structure_type"),
        rs.getString("structure_code"),
        rs.getLong("total_count")
      )
    );
  }

  /**
   * Convert DB result into Angular Chart.js / ApexCharts format
   */
  public Map<String, Object> getChartSummary(
    String circle,
    String division,
    String dc) {

    List<RawSummaryDTO> rawData =
      getRawSummary(circle, division, dc);

    System.out.println("Data size= "+rawData.size());
    System.out.println("Data = "+rawData.toString());

    Map<String, Map<String, Long>> grouped = new LinkedHashMap<>();
    Set<String> structureTypes = new LinkedHashSet<>();

    for (RawSummaryDTO row : rawData) {
//      System.out.println(row);
      String category = row.circleName() + "-" +
        row.divisionName() + "-" +
        row.dcName();

      grouped.putIfAbsent(category, new HashMap<>());
      grouped.get(category)
              .put(row.structureType(), row.totalCount());

      structureTypes.add(row.structureType());
    }

    List<String> categories = new ArrayList<>(grouped.keySet());
    List<Map<String, Object>> series = new ArrayList<>();

    for (String type : structureTypes) {

      List<Long> values = new ArrayList<>();

      for (String category : categories) {
        values.add(
          grouped.get(category)
            .getOrDefault(type, 0L)
        );
      }

      Map<String, Object> seriesEntry = new HashMap<>();
      seriesEntry.put("structure type", type);
      seriesEntry.put("count", values);

      series.add(seriesEntry);
    }

    Map<String, Object> response = new HashMap<>();
    response.put("Circle - Division - DC", categories);
    response.put("series", series);

    return response;
  }
}

//            SELECT
//                 c.circle_name,
//                 d.division_name,
//                 d.dc_name,
//                 d.structure_type,
//                 COUNT(*) AS total_count
//             FROM public.location_master c
//             JOIN (
//
//                 SELECT
//                s.circle_name,
//                     s.circle_code,
//                     s.division_name,
//                 s.division_code,
//                     s.dc_name,
//                     e.structure_type
//                 FROM auth.mpsubstation s
//                 JOIN electric.estimate_details_list e
//                     ON s.sub_station_code = e.structure_code
//
//                 UNION ALL
//
//                 SELECT
//                ss.circle_name,
//                     ss.circle_id AS circle_code,
//                     ss.division_name,
//                ss.division_id as division_code,
//                     ss.subdivision_name as dc_name,
//                     e.structure_type
//                 FROM electric.estimate_details_list e
//                 JOIN electric.support_structure ss
//                     ON ss.pole_code = e.structure_code
//
//             ) d ON c.circle_code = d.circle_code
