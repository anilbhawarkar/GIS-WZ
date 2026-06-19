package com.anilscript.GetAPIwz.repository;

import com.anilscript.GetAPIwz.dto.SubStationEstimateResponse;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class SubStationRepository {
    private final JdbcTemplate jdbcTemplate;

    public SubStationRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public List<SubStationEstimateResponse> findSubStationsWithEstimates() {

        String sql = """
            SELECT DISTINCT
                s.region_name,
                s.circle_name,
                s.division_name,
                s.sub_station_code,
                s.sub_station_name,
                e.estimateno,
                s.latitude,
                s.longitude
            FROM electric.sub_station_master s
            JOIN electric.estimate_details_list e
                 ON s.sub_station_code = e.structure_code
            WHERE e.estimateno IS NOT NULL
            ORDER BY
                s.region_name,
                s.circle_name,
                s.division_name,
                s.sub_station_name
        """;

        return jdbcTemplate.query(sql, subStationRowMapper);
    }

    private final RowMapper<SubStationEstimateResponse> subStationRowMapper =
            new RowMapper<>() {
                @Override
                public SubStationEstimateResponse mapRow(ResultSet rs, int rowNum)
                        throws SQLException {

                    SubStationEstimateResponse dto =
                            new SubStationEstimateResponse();

                    dto.setRegion(rs.getString("region_name"));
                    dto.setCircle(rs.getString("circle_name"));
                    dto.setDivision(rs.getString("division_name"));
                    dto.setSubstationCode(rs.getString("sub_station_code"));
                    dto.setSubstationName(rs.getString("sub_station_name"));
                    dto.setEstimateNumber(rs.getString("estimateno"));
                    dto.setLatitude(rs.getString("latitude"));
                    dto.setLongitude(rs.getString("longitude"));

                    return dto;
                }
            };
}

