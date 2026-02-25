package com.anilscript.GetAPIwz.repository;

import com.anilscript.GetAPIwz.model.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.tomcat.util.digester.ArrayStack;
import org.json.JSONException;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.ParameterizedPreparedStatementSetter;
import org.springframework.jdbc.core.SqlParameter;
import org.springframework.jdbc.object.GenericStoredProcedure;
import org.springframework.jdbc.object.StoredProcedure;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;
import java.util.Date;
import java.util.stream.Collectors;

import static io.netty.util.internal.StringUtil.isNullOrEmpty;

@Repository
public class SurveyDataSyncRepository {
  private DataSource dataSource;
  private JdbcTemplate jdbcTemplateObject;
  @Value("${spring.datasource.url}")
  private String url;
  @Value("${spring.datasource.username}")
  private String username;
  @Value("${spring.datasource.password}")
  private String password;

  @Autowired
  public void setDataSource(DataSource dataSource) {
    this.dataSource = dataSource;
    this.jdbcTemplateObject = new JdbcTemplate(dataSource);
  }

  public boolean syncFeederData(FeederData feeder_data) throws SQLException {
    boolean response = false;
    try {
      LocalDate localDate = LocalDate.now(ZoneId.of("GMT+05:30"));
      if (feeder_data != null) {
        String feeder_type = "";
        String feeder_code = "";
        RapdrpPole_11_kv pole = feeder_data.getPole_11_kv_data().get(0);
        if (pole != null) {
          feeder_type = pole.getFeeder_type();
          feeder_code = pole.getFeeder_code();
          StoredProcedure storedProcedure = new GenericStoredProcedure();
          storedProcedure.setDataSource(dataSource);
          storedProcedure.setSql("electric.delete_temp_survey_data");
          storedProcedure.setFunction(false);
          storedProcedure.declareParameter(new SqlParameter("_feeder_type", Types.VARCHAR));
          storedProcedure.declareParameter(new SqlParameter("_feeder_code", Types.VARCHAR));
          Map<String, Object> inParams = new HashMap<String, Object>();
          inParams.put("_feeder_type", feeder_type);
          inParams.put("_feeder_code", feeder_code);
          storedProcedure.compile();
          storedProcedure.execute(inParams);
        }
        if (feeder_data.pole_11_kv_data != null && feeder_data.getPole_11_kv_data().size() > 0) {
          final String support_structure_temp = "insert into electric.support_structure_temp(ogc_fid, pole_code, pole_type, support_structure_type, conductor_type, number_of_circuit, pole_location_type, sub_station_code, feeder_code, wkb_geometry, created_by, created_datetime, modified_by, modified_datetime, parent_pole_code, pole_ab_switch, conductor_size, objectid, pole_number, feeder_type,survey_type,scheme_type) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
          jdbcTemplateObject.batchUpdate(support_structure_temp, feeder_data.getPole_11_kv_data(), 500, new ParameterizedPreparedStatementSetter<RapdrpPole_11_kv>() {
            @Override
            public void setValues(PreparedStatement pStmt, RapdrpPole_11_kv poleObj) throws SQLException {
              pStmt.setString(1, String.valueOf(poleObj.getOgc_fid()));
              pStmt.setString(2, poleObj.getPole_code());
              pStmt.setString(3, String.valueOf(poleObj.getPole_type()));
              pStmt.setString(4, String.valueOf(poleObj.getSupport_structure_type()));
              pStmt.setString(5, String.valueOf(poleObj.getConductor_type()));
              pStmt.setString(6, String.valueOf(poleObj.getNumber_of_circuit()));
              pStmt.setString(7, "");
              pStmt.setString(8, poleObj.getSub_station_code());
              pStmt.setString(9, poleObj.getFeeder_code());
              pStmt.setString(10, poleObj.getWkb_geometry());
              pStmt.setString(11, poleObj.getCreated_by());
              pStmt.setString(12, isNullOrEmpty(poleObj.getCreated_datetime()) ? localDate.toString() : poleObj.getCreated_datetime().trim());
              pStmt.setString(13, poleObj.getModified_by());
              pStmt.setString(14, isNullOrEmpty(poleObj.getModified_datetime()) ? localDate.toString() : poleObj.getModified_datetime().trim());
              pStmt.setString(15, poleObj.getParent_pole_code());
              pStmt.setString(16, String.valueOf(poleObj.getPole_ab_switch()));
              pStmt.setString(17, String.valueOf(poleObj.getConductor_size()));
              pStmt.setString(18, poleObj.getObjectid());
              pStmt.setString(19, String.valueOf(poleObj.getPole_number()));
              pStmt.setString(20, poleObj.getFeeder_type());
              pStmt.setString(21, String.valueOf(poleObj.getSurvey_type() == null || poleObj.getSurvey_type().equalsIgnoreCase("null") || poleObj.getSurvey_type().trim().equalsIgnoreCase("") ? "EXISTING" : poleObj.getSurvey_type()));
              pStmt.setString(22, String.valueOf(poleObj.getScheme_type()));
            }
          });
        }
        if (feeder_data.ht_electric_line_data != null && feeder_data.getHt_electric_line_data().size() > 0) {
          final String electric_line_oh_ug_temp = "insert into electric.electric_line_oh_ug_temp(ogc_fid, from_shape_code, to_shape_code, sub_station_code, feeder_code, wkb_geometry, created_by, created_datetime, modified_by, modified_datetime, conductor_size, conductor_type, objectid, feeder_type,survey_type,scheme_type) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
          jdbcTemplateObject.batchUpdate(electric_line_oh_ug_temp, feeder_data.getHt_electric_line_data(), 500, new ParameterizedPreparedStatementSetter<RapdrpHTElectricLine>() {
            @Override
            public void setValues(PreparedStatement pStmt, RapdrpHTElectricLine lineObj) throws SQLException {
              pStmt.setString(1, String.valueOf(lineObj.getOgc_fid()));
              pStmt.setString(2, lineObj.getFrom_shape_code());
              pStmt.setString(3, lineObj.getTo_shape_code());
              pStmt.setString(4, lineObj.getSub_station_code());
              pStmt.setString(5, lineObj.getFeeder_code());
              pStmt.setString(6, lineObj.getWkb_geometry());
              pStmt.setString(7, lineObj.getCreated_by());
              pStmt.setString(8, isNullOrEmpty(lineObj.getCreated_datetime()) ? localDate.toString() : lineObj.getCreated_datetime().trim());
              pStmt.setString(9, lineObj.getModified_by());
              pStmt.setString(10, isNullOrEmpty(lineObj.getModified_datetime()) ? localDate.toString() : lineObj.getModified_datetime().trim());
              pStmt.setString(11, String.valueOf(lineObj.getConductor_size()));
              pStmt.setString(12, String.valueOf(lineObj.getConductor_type()));
              pStmt.setString(13, lineObj.getObjectid());
              pStmt.setString(14, lineObj.getFeeder_type());
              pStmt.setString(15, String.valueOf(lineObj.getSurvey_type() == null || lineObj.getSurvey_type().equalsIgnoreCase("null") || lineObj.getSurvey_type().trim().equalsIgnoreCase("") ? "EXISTING" : lineObj.getSurvey_type()));
              pStmt.setString(16, String.valueOf(lineObj.getScheme_type()));
            }
          });
        }
        if (feeder_data.dtr_11_04_kv_data != null && feeder_data.getDtr_11_04_kv_data().size() > 0) {
          final String distribution_transformer_temp = "insert into electric.distribution_transformer_temp(ogc_fid, dtr_code, dtr_name, dtr_phase, dtr_capacity, dtr_make, dtr_serial_number, dtr_metered, meter_make, meter_serial_number, meter_capacity, ct_ratio, pole_code, sub_station_code, feeder_code, wkb_geometry, created_by, created_datetime, modified_by, modified_datetime, parent_pole_code, pole_ab_switch, pole_type, support_structure_type, conductor_type, conductor_size, objectid, feeder_type,survey_type,scheme_type) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
          jdbcTemplateObject.batchUpdate(distribution_transformer_temp, feeder_data.getDtr_11_04_kv_data(), 500, new ParameterizedPreparedStatementSetter<RapdrpDTR_11_04_kv>() {
            @Override
            public void setValues(PreparedStatement pStmt, RapdrpDTR_11_04_kv dtr_11_04_kvObj) throws SQLException {
              pStmt.setString(1, String.valueOf(dtr_11_04_kvObj.getOgc_fid()));
              pStmt.setString(2, dtr_11_04_kvObj.getDtr_code());
              pStmt.setString(3, dtr_11_04_kvObj.getDtr_name());
              pStmt.setString(4, String.valueOf(dtr_11_04_kvObj.getDtr_phase()));
              pStmt.setString(5, String.valueOf(dtr_11_04_kvObj.getDtr_capacity()));
              pStmt.setString(6, dtr_11_04_kvObj.getDtr_make());
              pStmt.setString(7, dtr_11_04_kvObj.getDtr_serial_number());
              pStmt.setString(8, String.valueOf(dtr_11_04_kvObj.getDtr_metered()));
              pStmt.setString(9, String.valueOf(dtr_11_04_kvObj.getMeter_make()));
              pStmt.setString(10, dtr_11_04_kvObj.getMeter_serial_number());
              pStmt.setString(11, String.valueOf(dtr_11_04_kvObj.getMeter_capacity()));
              pStmt.setString(12, String.valueOf(dtr_11_04_kvObj.getCt_ratio()));
              pStmt.setString(13, dtr_11_04_kvObj.getPole_code());
              pStmt.setString(14, dtr_11_04_kvObj.getSub_station_code());
              pStmt.setString(15, dtr_11_04_kvObj.getFeeder_code());
              pStmt.setString(16, dtr_11_04_kvObj.getWkb_geometry());
              pStmt.setString(17, dtr_11_04_kvObj.getCreated_by());
              pStmt.setString(18, isNullOrEmpty(dtr_11_04_kvObj.getCreated_datetime()) ? localDate.toString() : dtr_11_04_kvObj.getCreated_datetime().trim());
              pStmt.setString(19, dtr_11_04_kvObj.getModified_by());
              pStmt.setString(20, isNullOrEmpty(dtr_11_04_kvObj.getModified_datetime()) ? localDate.toString() : dtr_11_04_kvObj.getModified_datetime().trim());
              pStmt.setString(21, dtr_11_04_kvObj.getParent_pole_code());
              pStmt.setString(22, String.valueOf(dtr_11_04_kvObj.getPole_ab_switch()));
              pStmt.setString(23, String.valueOf(dtr_11_04_kvObj.getPole_type()));
              pStmt.setString(24, String.valueOf(dtr_11_04_kvObj.getSupport_structure_type()));
              pStmt.setString(25, String.valueOf(dtr_11_04_kvObj.getConductor_type()));
              pStmt.setString(26, String.valueOf(dtr_11_04_kvObj.getConductor_size()));
              pStmt.setString(27, dtr_11_04_kvObj.getObjectid());
              pStmt.setString(28, dtr_11_04_kvObj.getFeeder_type());
              pStmt.setString(29, String.valueOf(dtr_11_04_kvObj.getSurvey_type() == null || dtr_11_04_kvObj.getSurvey_type().equalsIgnoreCase("null") || dtr_11_04_kvObj.getSurvey_type().trim().equalsIgnoreCase("") ? "EXISTING" : dtr_11_04_kvObj.getSurvey_type()));
              pStmt.setString(30, String.valueOf(dtr_11_04_kvObj.getScheme_type()));
            }
          });
        }
        if (feeder_data.substation_33_11_kv_data != null && feeder_data.getSubstation_33_11_kv_data().size() > 0) {
          final String electric_station_temp = "insert into electric.electric_station_temp(ogc_fid, sub_station_code, sub_station_name, wkb_geometry, created_by, created_datetime, modified_by, modified_datetime, objectid, feeder_code, feeder_type,ss_type,parent_pole_code,survey_type) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
          jdbcTemplateObject.batchUpdate(electric_station_temp, feeder_data.getSubstation_33_11_kv_data(), 500, new ParameterizedPreparedStatementSetter<RapdrpSubstation_33_11_kv>() {
            @Override
            public void setValues(PreparedStatement pStmt, RapdrpSubstation_33_11_kv substationObj) throws SQLException {
              pStmt.setString(1, String.valueOf(substationObj.getOgc_fid()));
              pStmt.setString(2, substationObj.getSub_station_code());
              pStmt.setString(3, substationObj.getSub_station_name());
              pStmt.setString(4, substationObj.getWkb_geometry());
              pStmt.setString(5, substationObj.getCreated_by());
              pStmt.setString(6, isNullOrEmpty(substationObj.getCreated_datetime()) ? localDate.toString() : substationObj.getCreated_datetime().trim());
              pStmt.setString(7, substationObj.getModified_by());
              pStmt.setString(8, isNullOrEmpty(substationObj.getModified_datetime()) ? localDate.toString() : substationObj.getModified_datetime().trim());
              pStmt.setString(9, substationObj.getObjectid());
              pStmt.setString(10, substationObj.getFeeder_code());
              pStmt.setString(11, substationObj.getFeeder_type());
              pStmt.setString(12, substationObj.getSs_type());
              pStmt.setString(13, substationObj.getParent_pole_code());
              pStmt.setString(14, String.valueOf(substationObj.getSurvey_type() == null || substationObj.getSurvey_type().equalsIgnoreCase("null") || substationObj.getSurvey_type().trim().equalsIgnoreCase("") ? "EXISTING" : substationObj.getSurvey_type()));
            }
          });
        }
        if (feeder_data.consumer_data != null && feeder_data.getConsumer_data().size() > 0) {
          final String consumer_temp = "insert into electric.consumer_temp(ogc_fid, parent_pole_code, sub_station_code, feeder_code, wkb_geometry, created_by, created_datetime, modified_by, modified_datetime, objectid, feeder_type, consumer_name, connection_number, contract_demand_in_kva, consumer_code, conductor_type, conductor_size,survey_type) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
          jdbcTemplateObject.batchUpdate(consumer_temp, feeder_data.getConsumer_data(), 500, new ParameterizedPreparedStatementSetter<RapdrpConsumer>() {
            @Override
            public void setValues(PreparedStatement pStmt, RapdrpConsumer consumerObj) throws SQLException {
              pStmt.setString(1, String.valueOf(consumerObj.getOgc_fid()));
              pStmt.setString(2, consumerObj.getParent_pole_code());
              pStmt.setString(3, consumerObj.getSub_station_code());
              pStmt.setString(4, consumerObj.getFeeder_code());
              pStmt.setString(5, consumerObj.getWkb_geometry());
              pStmt.setString(6, consumerObj.getCreated_by());
              pStmt.setString(7, isNullOrEmpty(consumerObj.getCreated_datetime()) ? localDate.toString() : consumerObj.getCreated_datetime().trim());
              pStmt.setString(8, consumerObj.getModified_by());
              pStmt.setString(9, isNullOrEmpty(consumerObj.getModified_datetime()) ? localDate.toString() : consumerObj.getModified_datetime().trim());
              pStmt.setString(10, consumerObj.getObjectid());
              pStmt.setString(11, consumerObj.getFeeder_type());
              pStmt.setString(12, consumerObj.getConsumer_name());
              pStmt.setString(13, consumerObj.getConnection_number());
              pStmt.setString(14, consumerObj.getContract_demand_in_kva());
              pStmt.setString(15, consumerObj.getConsumer_code());
              pStmt.setString(16, String.valueOf(consumerObj.getConductor_type()));
              pStmt.setString(17, String.valueOf(consumerObj.getConductor_size()));
              pStmt.setString(18, String.valueOf(consumerObj.getSurvey_type() == null || consumerObj.getSurvey_type().equalsIgnoreCase("null") || consumerObj.getSurvey_type().trim().equalsIgnoreCase("") ? "EXISTING" : consumerObj.getSurvey_type()));
            }
          });
        }
        if (feeder_data.deleted_data != null && feeder_data.getDeleted_data().size() > 0) {
          final String delete_temp_survey_data = "insert into electric.delete_temp_survey_data(objectid, feeder_code, feeder_type)values (?, ?, ?)";
          jdbcTemplateObject.batchUpdate(delete_temp_survey_data, feeder_data.getDeleted_data(), 500, new ParameterizedPreparedStatementSetter<RapdrpDeletedDataModel>() {
            @Override
            public void setValues(PreparedStatement pStmt, RapdrpDeletedDataModel deleteObj) throws SQLException {
              pStmt.setString(1, deleteObj.getObjectid());
              pStmt.setString(2, deleteObj.getFeeder_code());
              pStmt.setString(3, deleteObj.getFeeder_type());
            }
          });
        }
        if (pole != null) {
          StoredProcedure storedProcedure = new GenericStoredProcedure();
          storedProcedure.setDataSource(dataSource);
          storedProcedure.setSql("electric.update_main_table");
          storedProcedure.setFunction(false);
          storedProcedure.declareParameter(new SqlParameter("_feeder_type", Types.VARCHAR));
          storedProcedure.declareParameter(new SqlParameter("_feeder_code", Types.VARCHAR));
          Map<String, Object> inParams = new HashMap<String, Object>();
          inParams.put("_feeder_type", feeder_type);
          inParams.put("_feeder_code", feeder_code);
          storedProcedure.compile();
          storedProcedure.execute(inParams);
        }
        response = true;
        if (feeder_data.feeder_survey_completed == true) {
          try {
            List<Map<String, Object>> _surveyCompleteRows = jdbcTemplateObject.queryForList(" select * from electric._cs_complete_feeder_survey('" + feeder_data.feeder_code + "','" + feeder_data.username + "')");
            if (_surveyCompleteRows.size() > 0) {
              for (Map row : _surveyCompleteRows) {
                if ((Integer) row.get("_cs_complete_feeder_survey") == 1) {
                  response = true;
                } else {
                  response = false;
                }
              }
            }
          } catch (Exception ex) {
            response = false;
            throw ex;
          }
        }
      }
    } catch (Exception ex) {
      response = false;
      throw ex;
    }
    return response;
  }

  public List<RapdrpFeederMaster> getFeederList(String UserId) {
    List<RapdrpFeederMaster> _feedermasterdatalist = new ArrayList<RapdrpFeederMaster>();
    List<Feeder> kv_33_feedercode = new ArrayList<>();
    List<Feeder> kv_11_feedercode = new ArrayList<>();
    List<Feeder> kv_lt_feedercode = new ArrayList<>();
    Integer DivisionId = 0;
    try {
      List<Map<String, Object>> _feederMasterRows = jdbcTemplateObject.queryForList("select a.feeder_33_kv_code, a.feeder_11_kv_code, a.lt_feeder_code,c.divisionid,a.feeder_survey_type from electric.feeder_surveyor_tag a,auth.user_base_details b, auth.subdivision_master c where b.username=a.user_id and c.subdivisionid = b.subdivisionid and a.user_id='" + UserId + "' and a.is_complete=0 and is_completion_request=0 order by feeder_33_kv_code, feeder_11_kv_code, lt_feeder_code limit 1");
      if (_feederMasterRows.size() > 0) {
        for (Map row : _feederMasterRows) {
          Feeder fdt = new Feeder();
          if (row.get("feeder_33_kv_code") != null) {
            fdt.setFeeder_code(String.valueOf(row.get("feeder_33_kv_code")));
            fdt.setFeeder_survey_type(String.valueOf(row.get("feeder_survey_type") == null ? "" : row.get("feeder_survey_type")));
            kv_33_feedercode.add(fdt);
          } else if (row.get("feeder_11_kv_code") != null) {
            fdt.setFeeder_code(String.valueOf(row.get("feeder_11_kv_code")));
            fdt.setFeeder_survey_type(String.valueOf(row.get("feeder_survey_type") == null ? "" : row.get("feeder_survey_type")));
            kv_11_feedercode.add(fdt);
          } else if (row.get("lt_feeder_code") != null) {
            fdt.setFeeder_code(String.valueOf(row.get("lt_feeder_code")));
            fdt.setFeeder_survey_type(String.valueOf(row.get("feeder_survey_type") == null ? "" : row.get("feeder_survey_type")));
            kv_lt_feedercode.add(fdt);
          }
          DivisionId = row.get("divisionid") != null ? (Integer) row.get("divisionid") : 0;
        }
      }
      for (Integer i = 0; i < kv_11_feedercode.toArray().length; ++i) {
        Feeder feedercode = kv_11_feedercode.get(i);
        String sql = " select distinct 0 as id, name_of_region, code_of_region, name_of_circle, code_of_circle,(select divisionname from auth.division_master where divisionid = " + DivisionId + " limit 1) as name_of_division, " + DivisionId + " as code_of_division, code_of_distribution_center, name_of_distribution_center, code_of_33_11_kv_substation, name_of_33_11_kv_substation, code_of_11_kv_feeder, name_of_11_kv_feeder " +
          " from electric.feeder_master where code_of_11_kv_feeder in ('" + feedercode.getFeeder_code() + "')";
        List<Map<String, Object>> _kv_11_feedercodeRows = jdbcTemplateObject.queryForList(sql);
        if (_kv_11_feedercodeRows.size() > 0) {
          for (Map row : _kv_11_feedercodeRows) {
            RapdrpFeederMaster _feedermasterdata = new RapdrpFeederMaster();
            _feedermasterdata.setId((Integer) row.get("id"));
            _feedermasterdata.setName_of_region(String.valueOf(row.get("name_of_region")));
            _feedermasterdata.setCode_of_region(String.valueOf(row.get("code_of_region")));
            _feedermasterdata.setName_of_circle(String.valueOf(row.get("name_of_circle")));
            _feedermasterdata.setCode_of_circle(String.valueOf(row.get("code_of_circle")));
            _feedermasterdata.setName_of_division(String.valueOf(row.get("name_of_division")));
            _feedermasterdata.setCode_of_division(String.valueOf(row.get("code_of_division")));
            _feedermasterdata.setCode_of_33_11_kv_substation(String.valueOf(row.get("code_of_33_11_kv_substation")));
            _feedermasterdata.setName_of_33_11_kv_substation(String.valueOf(row.get("name_of_33_11_kv_substation")));
            _feedermasterdata.setCode_of_11_kv_feeder(String.valueOf(row.get("code_of_11_kv_feeder")));
            _feedermasterdata.setName_of_11_kv_feeder(String.valueOf(row.get("name_of_11_kv_feeder")));
            _feedermasterdata.setFeeder_type("11KV");
            _feedermasterdata.setSurvey_type(feedercode.getFeeder_survey_type());
            _feedermasterdatalist.add(_feedermasterdata);
          }
        }
      }
      for (Integer i = 0; i < kv_33_feedercode.toArray().length; ++i) {
        Feeder feedercode = kv_33_feedercode.get(i);
        String sql = " select distinct 0 as id, name_of_region, code_of_region, name_of_circle, code_of_circle,(select divisionname from auth.division_master where divisionid = " + DivisionId + " limit 1) as name_of_division, " + DivisionId + " as code_of_division,  code_of_ehv_substation, name_of_ehv_substation, code_of_33_kv_feeder, name_of_33_kv_feeder " +
          "from electric.feeder_master where code_of_33_kv_feeder in ('" + feedercode.getFeeder_code() + "')";
        List<Map<String, Object>> _kv_33_feedercodeRows = jdbcTemplateObject.queryForList(sql);
        if (_kv_33_feedercodeRows.size() > 0) {
          for (Map row : _kv_33_feedercodeRows) {
            RapdrpFeederMaster _feedermasterdata = new RapdrpFeederMaster();
            _feedermasterdata.setId((Integer) row.get("id"));
            _feedermasterdata.setName_of_region(String.valueOf(row.get("name_of_region")));
            _feedermasterdata.setCode_of_region(String.valueOf(row.get("code_of_region")));
            _feedermasterdata.setName_of_circle(String.valueOf(row.get("name_of_circle")));
            _feedermasterdata.setCode_of_circle(String.valueOf(row.get("code_of_circle")));
            _feedermasterdata.setName_of_division(String.valueOf(row.get("name_of_division")));
            _feedermasterdata.setCode_of_division(String.valueOf(row.get("code_of_division")));
            _feedermasterdata.setCode_of_33_11_kv_substation(String.valueOf(row.get("code_of_ehv_substation")));
            _feedermasterdata.setName_of_33_11_kv_substation(String.valueOf(row.get("name_of_ehv_substation")));
            _feedermasterdata.setCode_of_11_kv_feeder(String.valueOf(row.get("code_of_33_kv_feeder")));
            _feedermasterdata.setName_of_11_kv_feeder(String.valueOf(row.get("name_of_33_kv_feeder")));
            _feedermasterdata.setFeeder_type("33KV");
            _feedermasterdata.setSurvey_type(feedercode.getFeeder_survey_type());
            _feedermasterdatalist.add(_feedermasterdata);
          }
        }
      }
      for (Integer i = 0; i < kv_lt_feedercode.toArray().length; ++i) {
        Feeder feedercode = kv_lt_feedercode.get(i);
        String sql = " select distinct 0 as id, name_of_region, code_of_region, name_of_circle, code_of_circle,(select divisionname from auth.division_master where divisionid = " + DivisionId + " limit 1) as name_of_division, " + DivisionId + " as code_of_division, code_of_distribution_center, name_of_distribution_center, code_of_33_11_kv_substation, name_of_33_11_kv_substation, code_of_11_kv_feeder, name_of_11_kv_feeder,code_of_lt_kv_feeder, name_of_lt_kv_feeder " +
          " from electric.feeder_master where code_of_lt_kv_feeder in ('" + feedercode.getFeeder_code() + "')";
        List<Map<String, Object>> _kv_33_feedercodeRows = jdbcTemplateObject.queryForList(sql);
        if (_kv_33_feedercodeRows.size() > 0) {
          for (Map row : _kv_33_feedercodeRows) {
            RapdrpFeederMaster _feedermasterdata = new RapdrpFeederMaster();
            _feedermasterdata.setId((Integer) row.get("id"));
            _feedermasterdata.setName_of_region(String.valueOf(row.get("name_of_region")));
            _feedermasterdata.setCode_of_region(String.valueOf(row.get("code_of_region")));
            _feedermasterdata.setName_of_circle(String.valueOf(row.get("name_of_circle")));
            _feedermasterdata.setCode_of_circle(String.valueOf(row.get("code_of_circle")));
            _feedermasterdata.setName_of_division(String.valueOf(row.get("name_of_division")));
            _feedermasterdata.setCode_of_division(String.valueOf(row.get("code_of_division")));
            _feedermasterdata.setCode_of_33_11_kv_substation(String.valueOf(row.get("code_of_33_11_kv_substation")));
            _feedermasterdata.setName_of_33_11_kv_substation(String.valueOf(row.get("name_of_33_11_kv_substation")));
            _feedermasterdata.setCode_of_11_kv_feeder(String.valueOf(row.get("code_of_11_kv_feeder")));
            _feedermasterdata.setName_of_11_kv_feeder(String.valueOf(row.get("name_of_11_kv_feeder")));
            _feedermasterdata.setCode_of_11_kv_feeder(String.valueOf(row.get("code_of_lt_kv_feeder")));
            _feedermasterdata.setName_of_11_kv_feeder(String.valueOf(row.get("name_of_lt_kv_feeder")));
            _feedermasterdata.setFeeder_type("LTKV");
            _feedermasterdata.setSurvey_type(feedercode.getFeeder_survey_type());
            _feedermasterdatalist.add(_feedermasterdata);
          }
        }
      }
    } catch (Exception ex) {
      throw ex;
    }
    return _feedermasterdatalist;
  }

  public FeederDataList getFeederData(String feedercode, String UserId, String feeder_type) {
    feedercode = feedercode.trim();
    UserId = UserId.trim();
    feeder_type = feeder_type.trim().toLowerCase();
    FeederDataList feederDataList = new FeederDataList();
    feederDataList.feeder_data = new ArrayList<>();
    List<RapDrpMasterType> _masterdatalist = new ArrayList<RapDrpMasterType>();
    try {
      String sql = "";
      sql = " select _id,_name, _virtualtablename from electric._cs_get_feeder_ss_master_data()";
      List<Map<String, Object>> _masterQueryResult = jdbcTemplateObject.queryForList(sql);
      if (_masterQueryResult.size() > 0) {
        for (Map row : _masterQueryResult) {
          RapDrpMasterType _masterdata = new RapDrpMasterType();
          _masterdata.setId((Integer) row.get("_id"));
          _masterdata.setName(String.valueOf(row.get("_name")));
          _masterdata.setVirtualtablename(String.valueOf(row.get("_virtualtablename")));
          _masterdatalist.add(_masterdata);
        }
      }
      feederDataList.setDdl_master_data(_masterdatalist);
    } catch (Exception ex) {
      throw ex;
    }
    switch (feeder_type.trim().toUpperCase()) {
      case "":
      case "11KV":
        get11KVFeeder(feedercode, feeder_type, feederDataList);
        break;
      case "33KV":
        get33KVFeeder(feedercode, feeder_type, feederDataList);
        break;
      case "LTKV":
        getLTFeeder(feedercode, feeder_type, feederDataList);
        break;
      default:
    }
    return feederDataList;
  }

  public void get11KVFeeder(String feedercode, String feeder_type, FeederDataList feederDataList) {
    try {
      String sql = "";
      FeederData feederData = new FeederData();
      List<RapdrpDTR_11_04_kv> _dtrdatalist = new ArrayList<RapdrpDTR_11_04_kv>();
      List<RapdrpConsumer> _consumerdatalist = new ArrayList<RapdrpConsumer>();
      List<RapdrpHTElectricLine> _htelectriclinedatalist = new ArrayList<RapdrpHTElectricLine>();
      List<RapdrpMeter> _meterdatalist = new ArrayList<RapdrpMeter>();
      List<RapdrpPole_11_kv> _pole_11_kvdatalist = new ArrayList<RapdrpPole_11_kv>();
      List<RapdrpSubstation_33_11_kv> _substation_33_11_kvdatalist = new ArrayList<RapdrpSubstation_33_11_kv>();
      sql = "select distinct scheme_type,ogc_fid, dtr_code, dtr_name, dtr_phase, dtr_capacity," +
        "dtr_make, dtr_serial_number, dtr_metered, meter_make, meter_serial_number, " +
        "meter_capacity, ct_ratio, pole_code, sub_station_code, feeder_code, st_astext(wkb_geometry) AS wkb_geometry," +
        "parent_pole_code, pole_ab_switch, pole_type, support_structure_type, conductor_type, conductor_size,objectid,feeder_type,created_by,created_datetime,modified_by,modified_datetime,survey_type " +
        "from electric.distribution_transformer where lower(feeder_type) = '" + feeder_type + "' and feeder_code = trim('" + feedercode + "')";
      List<Map<String, Object>> _dtrQueryResult = jdbcTemplateObject.queryForList(sql);
      if (_dtrQueryResult.size() > 0) {
        for (Map row : _dtrQueryResult) {
          RapdrpDTR_11_04_kv _dtrdata = new RapdrpDTR_11_04_kv();
          _dtrdata.setOgc_fid((Integer) row.get("ogc_fid"));
          _dtrdata.setDtr_code(String.valueOf(row.get("dtr_code")));
          _dtrdata.setDtr_name(String.valueOf(row.get("dtr_name")));
          _dtrdata.setDtr_phase(row.get("dtr_phase") == null ? 0 : (Integer) row.get("dtr_phase"));
          _dtrdata.setDtr_capacity(row.get("dtr_capacity") == null ? 0 : (Integer) row.get("dtr_capacity"));
          _dtrdata.setDtr_make(String.valueOf(row.get("dtr_make")));
          _dtrdata.setDtr_serial_number(String.valueOf(row.get("dtr_serial_number")));
          _dtrdata.setDtr_metered(row.get("dtr_metered") == null ? 0 : (Integer) row.get("dtr_metered"));
          _dtrdata.setMeter_make(row.get("meter_make") == null ? 0 : (Integer) row.get("meter_make"));
          _dtrdata.setMeter_serial_number(String.valueOf(row.get("meter_serial_number")));
          _dtrdata.setMeter_capacity(row.get("meter_capacity") == null ? 0 : (Integer) row.get("meter_capacity"));
          _dtrdata.setCt_ratio(row.get("ct_ratio") == null ? 0 : (Integer) row.get("ct_ratio"));
          _dtrdata.setPole_code(String.valueOf(row.get("pole_code")));
          _dtrdata.setSub_station_code(String.valueOf(row.get("sub_station_code")));
          _dtrdata.setFeeder_code(String.valueOf(row.get("feeder_code")));
          _dtrdata.setWkb_geometry(String.valueOf(row.get("wkb_geometry") == null ? "" : row.get("wkb_geometry")));
          _dtrdata.setParent_pole_code(String.valueOf(row.get("parent_pole_code")));
          _dtrdata.setPole_ab_switch(row.get("pole_ab_switch") == null ? 0 : (Integer) row.get("pole_ab_switch"));
          _dtrdata.setPole_type(row.get("pole_type") == null ? 0 : (Integer) row.get("pole_type"));
          _dtrdata.setSupport_structure_type(row.get("support_structure_type") == null ? 0 : (Integer) row.get("support_structure_type"));
          _dtrdata.setConductor_type(row.get("conductor_type") == null ? 0 : (Integer) row.get("conductor_type"));
          _dtrdata.setConductor_size(row.get("conductor_size") == null ? 0 : (Integer) row.get("conductor_size"));
          _dtrdata.setObjectid(String.valueOf(row.get("objectid")));
          _dtrdata.setFeeder_type(String.valueOf(row.get("feeder_type")));
          _dtrdata.setCreated_by(String.valueOf(row.get("created_by") == null ? "" : row.get("created_by")));
          _dtrdata.setCreated_datetime(String.valueOf(row.get("created_datetime") == null ? "" : row.get("created_datetime")));
          _dtrdata.setModified_by(String.valueOf(row.get("modified_by") == null ? "" : row.get("modified_by")));
          _dtrdata.setModified_datetime(String.valueOf(row.get("modified_datetime") == null ? "" : row.get("modified_datetime")));
          _dtrdata.setSurvey_type(String.valueOf(row.get("survey_type") == null ? "" : row.get("survey_type")));
          _dtrdata.setIs_modified(false);
          _dtrdata.setScheme_type(row.get("scheme_type") == null ? 0 : (Integer) row.get("scheme_type"));
          _dtrdatalist.add(_dtrdata);
        }
      }
      feederData.setDtr_11_04_kv_data(_dtrdatalist);
      sql = "select ogc_fid, parent_pole_code, sub_station_code, feeder_code, st_astext(wkb_geometry) as wkb_geometry,objectid,feeder_type,created_by,created_datetime,modified_by,modified_datetime, consumer_name, connection_number, contract_demand_in_kva,consumer_code,conductor_type,conductor_size,survey_type from electric.consumer where  lower(feeder_type) = '" + feeder_type + "' and  feeder_code = trim('" + feedercode + "')";
      List<Map<String, Object>> _consumerQueryResult = jdbcTemplateObject.queryForList(sql);
      if (_consumerQueryResult.size() > 0) {
        for (Map row : _consumerQueryResult) {
          RapdrpConsumer _consumerdata = new RapdrpConsumer();
          _consumerdata.setOgc_fid((Integer) row.get("ogc_fid"));
          _consumerdata.setParent_pole_code(String.valueOf(row.get("parent_pole_code")));
          _consumerdata.setSub_station_code(String.valueOf(row.get("sub_station_code")));
          _consumerdata.setFeeder_code(String.valueOf(row.get("feeder_code")));
          _consumerdata.setWkb_geometry(String.valueOf(row.get("wkb_geometry") == null ? "" : row.get("wkb_geometry")));
          _consumerdata.setObjectid(String.valueOf(row.get("objectid")));
          _consumerdata.setFeeder_type(String.valueOf(row.get("feeder_type")));
          _consumerdata.setCreated_by(String.valueOf(row.get("created_by") == null ? "" : row.get("created_by")));
          _consumerdata.setCreated_datetime(String.valueOf(row.get("created_datetime") == null ? "" : row.get("created_datetime")));
          _consumerdata.setModified_by(String.valueOf(row.get("modified_by") == null ? "" : row.get("modified_by")));
          _consumerdata.setModified_datetime(String.valueOf(row.get("modified_datetime") == null ? "" : row.get("modified_datetime")));
          _consumerdata.setConsumer_name(String.valueOf(row.get("consumer_name")));
          _consumerdata.setConnection_number(String.valueOf(row.get("connection_number")));
          _consumerdata.setContract_demand_in_kva(String.valueOf(row.get("contract_demand_in_kva")));
          _consumerdata.setConsumer_code(String.valueOf(row.get("consumer_code")));
          _consumerdata.setConductor_type(row.get("conductor_type") == null ? 0 : (Integer) row.get("conductor_type"));
          _consumerdata.setConductor_size(row.get("conductor_size") == null ? 0 : (Integer) row.get("conductor_size"));
          _consumerdata.setSurvey_type(String.valueOf(row.get("survey_type") == null ? "" : row.get("survey_type")));
          _consumerdata.setIs_modified(false);
          _consumerdatalist.add(_consumerdata);
        }
        feederData.setConsumer_data(_consumerdatalist);
      }
      sql = "select scheme_type,ogc_fid, from_shape_code, to_shape_code, sub_station_code, feeder_code, (case when st_astext(st_linemerge(wkb_geometry))='GEOMETRYCOLLECTION EMPTY' then st_astext(wkb_geometry) else st_astext(st_linemerge(wkb_geometry))end) as wkb_geometry,conductor_type,conductor_size,objectid,feeder_type,created_by,created_datetime,modified_by,modified_datetime,survey_type from electric.electric_line_oh_ug where  lower(feeder_type) = '" + feeder_type + "' and  feeder_code = trim('" + feedercode + "')";
      List<Map<String, Object>> _htelectriclinedataQueryResult = jdbcTemplateObject.queryForList(sql);
      if (_htelectriclinedataQueryResult.size() > 0) {
        for (Map row : _htelectriclinedataQueryResult) {
          RapdrpHTElectricLine _htelectriclinedata = new RapdrpHTElectricLine();
          _htelectriclinedata.setOgc_fid((Integer) row.get("ogc_fid"));
          _htelectriclinedata.setFrom_shape_code(String.valueOf(row.get("from_shape_code")));
          _htelectriclinedata.setTo_shape_code(String.valueOf(row.get("to_shape_code")));
          _htelectriclinedata.setSub_station_code(String.valueOf(row.get("sub_station_code")));
          _htelectriclinedata.setFeeder_code(String.valueOf(row.get("feeder_code")));
          _htelectriclinedata.setWkb_geometry(String.valueOf(row.get("wkb_geometry") == null ? "" : row.get("wkb_geometry")));
          _htelectriclinedata.setConductor_type(row.get("conductor_type") == null ? 0 : (Integer) row.get("conductor_type"));
          _htelectriclinedata.setConductor_size(row.get("conductor_size") == null ? 0 : (Integer) row.get("conductor_size"));
          _htelectriclinedata.setObjectid(String.valueOf(row.get("objectid")));
          _htelectriclinedata.setFeeder_type(String.valueOf(row.get("feeder_type")));
          _htelectriclinedata.setCreated_by(String.valueOf(row.get("created_by") == null ? "" : row.get("created_by")));
          _htelectriclinedata.setCreated_datetime(String.valueOf(row.get("created_datetime") == null ? "" : row.get("created_datetime")));
          _htelectriclinedata.setModified_by(String.valueOf(row.get("modified_by") == null ? "" : row.get("modified_by")));
          _htelectriclinedata.setModified_datetime(String.valueOf(row.get("modified_datetime") == null ? "" : row.get("modified_datetime")));
          _htelectriclinedata.setSurvey_type(String.valueOf(row.get("survey_type") == null ? "" : row.get("survey_type")));
          _htelectriclinedata.setIs_modified(false);
          _htelectriclinedata.setScheme_type(row.get("scheme_type") == null ? 0 : (Integer) row.get("scheme_type"));
          _htelectriclinedatalist.add(_htelectriclinedata);
        }
      }
      feederData.setHt_electric_line_data(_htelectriclinedatalist);
      sql = "select scheme_type,ogc_fid, pole_code, subtypecd as pole_type, support_structure_type, conductor_type, number_of_circuit, sub_station_code, feeder_code, st_astext(wkb_geometry) as wkb_geometry,parent_pole_code,pole_ab_switch,conductor_size,objectid,pole_number,feeder_type,created_by,created_datetime,modified_by,modified_datetime,survey_type from electric.support_structure where  lower(feeder_type) = '" + feeder_type + "' and  feeder_code = trim('" + feedercode + "')";
      List<Map<String, Object>> _pole_11_kvdataQueryResult = jdbcTemplateObject.queryForList(sql);
      if (_pole_11_kvdataQueryResult.size() > 0) {
        for (Map row : _pole_11_kvdataQueryResult) {
          RapdrpPole_11_kv _rapdrppole_11_kvdata = new RapdrpPole_11_kv();
          _rapdrppole_11_kvdata.setOgc_fid((Integer) row.get("ogc_fid"));
          _rapdrppole_11_kvdata.setPole_code(String.valueOf(row.get("pole_code")));
          _rapdrppole_11_kvdata.setPole_type(row.get("pole_type") == null ? Long.valueOf(0) : (Long) row.get("pole_type"));
          _rapdrppole_11_kvdata.setSupport_structure_type(row.get("support_structure_type") == null ? 0 : (Integer) row.get("support_structure_type"));
          _rapdrppole_11_kvdata.setConductor_type(row.get("conductor_type") == null ? 0 : (Integer) row.get("conductor_type"));
          _rapdrppole_11_kvdata.setNumber_of_circuit(row.get("number_of_circuit") == null ? 0 : (Integer) row.get("number_of_circuit"));
          _rapdrppole_11_kvdata.setSub_station_code(String.valueOf(row.get("sub_station_code")));
          _rapdrppole_11_kvdata.setFeeder_code(String.valueOf(row.get("feeder_code")));
          _rapdrppole_11_kvdata.setWkb_geometry(String.valueOf(row.get("wkb_geometry") == null ? "" : row.get("wkb_geometry")));
          _rapdrppole_11_kvdata.setParent_pole_code(String.valueOf(row.get("parent_pole_code")));
          _rapdrppole_11_kvdata.setPole_ab_switch(row.get("pole_ab_switch") == null ? 0 : (Integer) row.get("pole_ab_switch"));
          _rapdrppole_11_kvdata.setConductor_size(row.get("conductor_size") == null ? 0 : (Integer) row.get("conductor_size"));
          _rapdrppole_11_kvdata.setObjectid(String.valueOf(row.get("objectid")));
          _rapdrppole_11_kvdata.setPole_number(row.get("pole_number") == null ? 0 : (Integer) row.get("pole_number"));
          _rapdrppole_11_kvdata.setFeeder_type(String.valueOf(row.get("feeder_type")));
          _rapdrppole_11_kvdata.setCreated_by(String.valueOf(row.get("created_by") == null ? "" : row.get("created_by")));
          _rapdrppole_11_kvdata.setCreated_datetime(String.valueOf(row.get("created_datetime") == null ? "" : row.get("created_datetime")));
          _rapdrppole_11_kvdata.setModified_by(String.valueOf(row.get("modified_by") == null ? "" : row.get("modified_by")));
          _rapdrppole_11_kvdata.setModified_datetime(String.valueOf(row.get("modified_datetime") == null ? "" : row.get("modified_datetime")));
          _rapdrppole_11_kvdata.setSurvey_type(String.valueOf(row.get("survey_type") == null ? "" : row.get("survey_type")));
          _rapdrppole_11_kvdata.setIs_modified(false);
          _rapdrppole_11_kvdata.setScheme_type(row.get("scheme_type") == null ? 0 : (Integer) row.get("scheme_type"));
          _pole_11_kvdatalist.add(_rapdrppole_11_kvdata);
        }
      }
      feederData.setPole_11_kv_data(_pole_11_kvdatalist);
      sql = "select distinct ogc_fid, sub_station_code, sub_station_name, st_astext(wkb_geometry) as wkb_geometry,objectid,'' as feeder_type,created_by,created_datetime,modified_by,modified_datetime,'' as feeder_code,ss_type,parent_pole_code,survey_type from electric.electric_station ss " +
        "inner join electric.feeder_master fm on ss.sub_station_code = fm.code_of_33_11_kv_substation where  fm.code_of_11_kv_feeder = trim('" + feedercode + "')";
      List<Map<String, Object>> _substation_33_11_kvQueryResult = jdbcTemplateObject.queryForList(sql);
      if (_substation_33_11_kvQueryResult.size() > 0) {
        for (Map row : _substation_33_11_kvQueryResult) {
          RapdrpSubstation_33_11_kv _substation_33_11_kvdata = new RapdrpSubstation_33_11_kv();
          _substation_33_11_kvdata.setOgc_fid((Integer) row.get("ogc_fid"));
          _substation_33_11_kvdata.setSub_station_code(String.valueOf(row.get("sub_station_code")));
          _substation_33_11_kvdata.setSub_station_name(String.valueOf(row.get("sub_station_name")));
          _substation_33_11_kvdata.setWkb_geometry(String.valueOf(row.get("wkb_geometry") == null ? "" : row.get("wkb_geometry")));
          _substation_33_11_kvdata.setObjectid(String.valueOf(row.get("objectid")));
          _substation_33_11_kvdata.setFeeder_code(String.valueOf(row.get("feeder_code")));
          _substation_33_11_kvdata.setFeeder_type(String.valueOf(row.get("feeder_type")));
          _substation_33_11_kvdata.setCreated_by(String.valueOf(row.get("created_by") == null ? "" : row.get("created_by")));
          _substation_33_11_kvdata.setCreated_datetime(String.valueOf(row.get("created_datetime") == null ? "" : row.get("created_datetime")));
          _substation_33_11_kvdata.setModified_by(String.valueOf(row.get("modified_by") == null ? "" : row.get("modified_by")));
          _substation_33_11_kvdata.setModified_datetime(String.valueOf(row.get("modified_datetime") == null ? "" : row.get("modified_datetime")));
          _substation_33_11_kvdata.setSs_type(String.valueOf(row.get("ss_type")));
          _substation_33_11_kvdata.setParent_pole_code(String.valueOf(row.get("parent_pole_code")));
          _substation_33_11_kvdata.setSurvey_type(String.valueOf(row.get("survey_type") == null ? "" : row.get("survey_type")));
          _substation_33_11_kvdata.setIs_modified(false);
          _substation_33_11_kvdatalist.add(_substation_33_11_kvdata);
        }
      }
      feederData.setSubstation_33_11_kv_data(_substation_33_11_kvdatalist);
      feederDataList.feeder_data.add(feederData);
    } catch (Exception ex) {
      throw ex;
    }
  }

  public void get33KVFeeder(String feedercode, String feeder_type, FeederDataList feederDataList) {
    try {
      String sql = "";
      FeederData feederData = new FeederData();
      List<RapdrpHTElectricLine> _htelectriclinedatalist = new ArrayList<RapdrpHTElectricLine>();
      List<RapdrpPole_11_kv> _pole_11_kvdatalist = new ArrayList<RapdrpPole_11_kv>();
      List<RapdrpSubstation_33_11_kv> _substation_33_11_kvdatalist = new ArrayList<RapdrpSubstation_33_11_kv>();
      List<RapdrpConsumer> _consumerdatalist = new ArrayList<RapdrpConsumer>();
      sql = "select scheme_type,ogc_fid, from_shape_code, to_shape_code, sub_station_code, feeder_code, (case when st_astext(st_linemerge(wkb_geometry))='GEOMETRYCOLLECTION EMPTY' then st_astext(wkb_geometry) else st_astext(st_linemerge(wkb_geometry))end) as wkb_geometry,conductor_type,conductor_size,objectid,feeder_type,created_by,created_datetime,modified_by,modified_datetime,survey_type from electric.electric_line_oh_ug where  lower(feeder_type) = '" + feeder_type + "' and  feeder_code = trim('" + feedercode + "')";
      List<Map<String, Object>> _htelectriclinedataQueryResult = jdbcTemplateObject.queryForList(sql);
      if (_htelectriclinedataQueryResult.size() > 0) {
        for (Map row : _htelectriclinedataQueryResult) {
          RapdrpHTElectricLine _htelectriclinedata = new RapdrpHTElectricLine();
          _htelectriclinedata.setOgc_fid((Integer) row.get("ogc_fid"));
          _htelectriclinedata.setFrom_shape_code(String.valueOf(row.get("from_shape_code")));
          _htelectriclinedata.setTo_shape_code(String.valueOf(row.get("to_shape_code")));
          _htelectriclinedata.setSub_station_code(String.valueOf(row.get("sub_station_code")));
          _htelectriclinedata.setFeeder_code(String.valueOf(row.get("feeder_code")));
          _htelectriclinedata.setWkb_geometry(String.valueOf(row.get("wkb_geometry") == null ? "" : row.get("wkb_geometry")));
          _htelectriclinedata.setConductor_type(row.get("conductor_type") == null ? 0 : (Integer) row.get("conductor_type"));
          _htelectriclinedata.setConductor_size(row.get("conductor_size") == null ? 0 : (Integer) row.get("conductor_size"));
          _htelectriclinedata.setObjectid(String.valueOf(row.get("objectid")));
          _htelectriclinedata.setFeeder_type(String.valueOf(row.get("feeder_type")));
          _htelectriclinedata.setCreated_by(String.valueOf(row.get("created_by") == null ? "" : row.get("created_by")));
          _htelectriclinedata.setCreated_datetime(String.valueOf(row.get("created_datetime") == null ? "" : row.get("created_datetime")));
          _htelectriclinedata.setModified_by(String.valueOf(row.get("modified_by") == null ? "" : row.get("modified_by")));
          _htelectriclinedata.setModified_datetime(String.valueOf(row.get("modified_datetime") == null ? "" : row.get("modified_datetime")));
          _htelectriclinedata.setSurvey_type(String.valueOf(row.get("survey_type") == null ? "" : row.get("survey_type")));
          _htelectriclinedata.setIs_modified(false);
          _htelectriclinedata.setScheme_type(row.get("scheme_type") == null ? 0 : (Integer) row.get("scheme_type"));
          _htelectriclinedatalist.add(_htelectriclinedata);
        }
      }
      feederData.setHt_electric_line_data(_htelectriclinedatalist);
      sql = "select scheme_type,ogc_fid, pole_code, subtypecd as pole_type, support_structure_type, conductor_type, number_of_circuit, sub_station_code, feeder_code, st_astext(wkb_geometry) as wkb_geometry,parent_pole_code,pole_ab_switch,conductor_size,objectid,pole_number,feeder_type,created_by,created_datetime,modified_by,modified_datetime,survey_type  from electric.support_structure where  lower(feeder_type) = '" + feeder_type + "' and  feeder_code = trim('" + feedercode + "')";
      List<Map<String, Object>> _pole_11_kvdataQueryResult = jdbcTemplateObject.queryForList(sql);
      if (_pole_11_kvdataQueryResult.size() > 0) {
        for (Map row : _pole_11_kvdataQueryResult) {
          RapdrpPole_11_kv _rapdrppole_11_kvdata = new RapdrpPole_11_kv();
          _rapdrppole_11_kvdata.setOgc_fid((Integer) row.get("ogc_fid"));
          _rapdrppole_11_kvdata.setPole_code(String.valueOf(row.get("pole_code")));
          _rapdrppole_11_kvdata.setPole_type(row.get("pole_type") == null ? Long.valueOf(0) : (Long) row.get("pole_type"));
          _rapdrppole_11_kvdata.setSupport_structure_type(row.get("support_structure_type") == null ? 0 : (Integer) row.get("support_structure_type"));
          _rapdrppole_11_kvdata.setConductor_type(row.get("conductor_type") == null ? 0 : (Integer) row.get("conductor_type"));
          _rapdrppole_11_kvdata.setNumber_of_circuit(row.get("number_of_circuit") == null ? 0 : (Integer) row.get("number_of_circuit"));
          _rapdrppole_11_kvdata.setSub_station_code(String.valueOf(row.get("sub_station_code")));
          _rapdrppole_11_kvdata.setFeeder_code(String.valueOf(row.get("feeder_code")));
          _rapdrppole_11_kvdata.setWkb_geometry(String.valueOf(row.get("wkb_geometry") == null ? "" : row.get("wkb_geometry")));
          _rapdrppole_11_kvdata.setParent_pole_code(String.valueOf(row.get("parent_pole_code")));
          _rapdrppole_11_kvdata.setPole_ab_switch(row.get("pole_ab_switch") == null ? 0 : (Integer) row.get("pole_ab_switch"));
          _rapdrppole_11_kvdata.setConductor_size(row.get("conductor_size") == null ? 0 : (Integer) row.get("conductor_size"));
          _rapdrppole_11_kvdata.setObjectid(String.valueOf(row.get("objectid")));
          _rapdrppole_11_kvdata.setPole_number(row.get("pole_number") == null ? 0 : (Integer) row.get("pole_number"));
          _rapdrppole_11_kvdata.setFeeder_type(String.valueOf(row.get("feeder_type")));
          _rapdrppole_11_kvdata.setCreated_by(String.valueOf(row.get("created_by") == null ? "" : row.get("created_by")));
          _rapdrppole_11_kvdata.setCreated_datetime(String.valueOf(row.get("created_datetime") == null ? "" : row.get("created_datetime")));
          _rapdrppole_11_kvdata.setModified_by(String.valueOf(row.get("modified_by") == null ? "" : row.get("modified_by")));
          _rapdrppole_11_kvdata.setModified_datetime(String.valueOf(row.get("modified_datetime") == null ? "" : row.get("modified_datetime")));
          _rapdrppole_11_kvdata.setSurvey_type(String.valueOf(row.get("survey_type") == null ? "" : row.get("survey_type")));
          _rapdrppole_11_kvdata.setIs_modified(false);
          _rapdrppole_11_kvdata.setScheme_type(row.get("scheme_type") == null ? 0 : (Integer) row.get("scheme_type"));
          _pole_11_kvdatalist.add(_rapdrppole_11_kvdata);
        }
      }
      feederData.setPole_11_kv_data(_pole_11_kvdatalist);
      sql = "select distinct ogc_fid, sub_station_code, sub_station_name, coalesce(st_astext(wkb_geometry),'') as wkb_geometry,objectid,'' as feeder_type,created_by,created_datetime,modified_by,modified_datetime,'' as feeder_code,coalesce(ss_type,'132KVSS') as ss_type,coalesce(parent_pole_code,'') as parent_pole_code,survey_type " +
        "from electric.electric_station ss inner join electric.feeder_master fm on ss.sub_station_code = fm.code_of_ehv_substation " +
        "where  fm.code_of_33_kv_feeder = trim('" + feedercode + "') union select distinct ogc_fid,sub_station_code, sub_station_name, coalesce(st_astext(wkb_geometry),'') as wkb_geometry,objectid,'' as feeder_type,created_by,created_datetime,modified_by,modified_datetime,'' as feeder_code,coalesce(ss_type,'33KVSS') as ss_type,coalesce(parent_pole_code,'') as parent_pole_code,survey_type  " +
        "from electric.electric_station ss inner join electric.feeder_master fm on ss.sub_station_code = fm.code_of_33_11_kv_substation where  fm.code_of_33_kv_feeder = trim('" + feedercode + "')";
      List<Map<String, Object>> _substation_33_11_kvQueryResult = jdbcTemplateObject.queryForList(sql);
      if (_substation_33_11_kvQueryResult.size() > 0) {
        for (Map row : _substation_33_11_kvQueryResult) {
          RapdrpSubstation_33_11_kv _substation_33_11_kvdata = new RapdrpSubstation_33_11_kv();
          _substation_33_11_kvdata.setOgc_fid((Integer) row.get("ogc_fid"));
          _substation_33_11_kvdata.setSub_station_code(String.valueOf(row.get("sub_station_code")));
          _substation_33_11_kvdata.setSub_station_name(String.valueOf(row.get("sub_station_name")));
          _substation_33_11_kvdata.setWkb_geometry(String.valueOf(row.get("wkb_geometry") == null ? "" : row.get("wkb_geometry")));
          _substation_33_11_kvdata.setObjectid(String.valueOf(row.get("objectid")));
          _substation_33_11_kvdata.setFeeder_code(String.valueOf(row.get("feeder_code")));
          _substation_33_11_kvdata.setFeeder_type(String.valueOf(row.get("feeder_type")));
          _substation_33_11_kvdata.setCreated_by(String.valueOf(row.get("created_by") == null ? "" : row.get("created_by")));
          _substation_33_11_kvdata.setCreated_datetime(String.valueOf(row.get("created_datetime") == null ? "" : row.get("created_datetime")));
          _substation_33_11_kvdata.setModified_by(String.valueOf(row.get("modified_by") == null ? "" : row.get("modified_by")));
          _substation_33_11_kvdata.setModified_datetime(String.valueOf(row.get("modified_datetime") == null ? "" : row.get("modified_datetime")));
          _substation_33_11_kvdata.setSs_type(String.valueOf(row.get("ss_type")));
          _substation_33_11_kvdata.setParent_pole_code(String.valueOf(row.get("parent_pole_code")));
          _substation_33_11_kvdata.setSurvey_type(String.valueOf(row.get("survey_type") == null ? "" : row.get("survey_type")));
          _substation_33_11_kvdata.setIs_modified(false);
          _substation_33_11_kvdatalist.add(_substation_33_11_kvdata);
        }
      }
      feederData.setSubstation_33_11_kv_data(_substation_33_11_kvdatalist);
      sql = "select ogc_fid, parent_pole_code, sub_station_code, feeder_code, st_astext(wkb_geometry) as wkb_geometry,objectid,feeder_type,created_by,created_datetime,modified_by,modified_datetime, consumer_name, connection_number, contract_demand_in_kva,consumer_code,conductor_type,conductor_size,survey_type from electric.consumer where  lower(feeder_type) = '" + feeder_type + "' and  feeder_code = trim('" + feedercode + "')";
      List<Map<String, Object>> _consumerQueryResult = jdbcTemplateObject.queryForList(sql);
      if (_consumerQueryResult.size() > 0) {
        for (Map row : _consumerQueryResult) {
          RapdrpConsumer _consumerdata = new RapdrpConsumer();
          _consumerdata.setOgc_fid((Integer) row.get("ogc_fid"));
          _consumerdata.setParent_pole_code(String.valueOf(row.get("parent_pole_code")));
          _consumerdata.setSub_station_code(String.valueOf(row.get("sub_station_code")));
          _consumerdata.setFeeder_code(String.valueOf(row.get("feeder_code")));
          _consumerdata.setWkb_geometry(String.valueOf(row.get("wkb_geometry") == null ? "" : row.get("wkb_geometry")));
          _consumerdata.setObjectid(String.valueOf(row.get("objectid")));
          _consumerdata.setFeeder_type(String.valueOf(row.get("feeder_type")));
          _consumerdata.setCreated_by(String.valueOf(row.get("created_by") == null ? "" : row.get("created_by")));
          _consumerdata.setCreated_datetime(String.valueOf(row.get("created_datetime") == null ? "" : row.get("created_datetime")));
          _consumerdata.setModified_by(String.valueOf(row.get("modified_by") == null ? "" : row.get("modified_by")));
          _consumerdata.setModified_datetime(String.valueOf(row.get("modified_datetime") == null ? "" : row.get("modified_datetime")));
          _consumerdata.setConsumer_name(String.valueOf(row.get("consumer_name")));
          _consumerdata.setConnection_number(String.valueOf(row.get("connection_number")));
          _consumerdata.setContract_demand_in_kva(String.valueOf(row.get("contract_demand_in_kva")));
          _consumerdata.setConsumer_code(String.valueOf(row.get("consumer_code")));
          _consumerdata.setConductor_type(row.get("conductor_type") == null ? 0 : (Integer) row.get("conductor_type"));
          _consumerdata.setConductor_size(row.get("conductor_size") == null ? 0 : (Integer) row.get("conductor_size"));
          _consumerdata.setSurvey_type(String.valueOf(row.get("survey_type") == null ? "" : row.get("survey_type")));
          _consumerdata.setIs_modified(false);
          _consumerdatalist.add(_consumerdata);
        }
        feederData.setConsumer_data(_consumerdatalist);
      }
      feederDataList.feeder_data.add(feederData);
    } catch (Exception ex) {
      throw ex;
    }
  }

  public void getLTFeeder(String feedercode, String feeder_type, FeederDataList feederDataList) {
    try {
      String sql = "";
      FeederData feederData = new FeederData();
      List<RapdrpDTR_11_04_kv> _dtrdatalist = new ArrayList<RapdrpDTR_11_04_kv>();
      List<RapdrpHTElectricLine> _htelectriclinedatalist = new ArrayList<RapdrpHTElectricLine>();
      List<RapdrpPole_11_kv> _pole_11_kvdatalist = new ArrayList<RapdrpPole_11_kv>();
      sql = "select distinct scheme_type,ogc_fid, dtr_code, dtr_name, dtr_phase, dtr_capacity," +
        "dtr_make, dtr_serial_number, dtr_metered, meter_make, meter_serial_number, " +
        "meter_capacity, ct_ratio, pole_code, sub_station_code, feeder_code, st_astext(wkb_geometry) AS wkb_geometry," +
        "parent_pole_code, pole_ab_switch, pole_type, support_structure_type, conductor_type, conductor_size,objectid,feeder_type,created_by,created_datetime,modified_by,modified_datetime,survey_type " +
        "from electric.distribution_transformer where dtr_unique_code = trim('" + feedercode + "')";
      List<Map<String, Object>> _dtrQueryResult = jdbcTemplateObject.queryForList(sql);
      if (_dtrQueryResult.size() > 0) {
        for (Map row : _dtrQueryResult) {
          RapdrpDTR_11_04_kv _dtrdata = new RapdrpDTR_11_04_kv();
          _dtrdata.setOgc_fid((Integer) row.get("ogc_fid"));
          _dtrdata.setDtr_code(String.valueOf(row.get("dtr_code")));
          _dtrdata.setDtr_name(String.valueOf(row.get("dtr_name")));
          _dtrdata.setDtr_phase(row.get("dtr_phase") == null ? 0 : (Integer) row.get("dtr_phase"));
          _dtrdata.setDtr_capacity(row.get("dtr_capacity") == null ? 0 : (Integer) row.get("dtr_capacity"));
          _dtrdata.setDtr_make(String.valueOf(row.get("dtr_make")));
          _dtrdata.setDtr_serial_number(String.valueOf(row.get("dtr_serial_number")));
          _dtrdata.setDtr_metered(row.get("dtr_metered") == null ? 0 : (Integer) row.get("dtr_metered"));
          _dtrdata.setMeter_make(row.get("meter_make") == null ? 0 : (Integer) row.get("meter_make"));
          _dtrdata.setMeter_serial_number(String.valueOf(row.get("meter_serial_number")));
          _dtrdata.setMeter_capacity(row.get("meter_capacity") == null ? 0 : (Integer) row.get("meter_capacity"));
          _dtrdata.setCt_ratio(row.get("ct_ratio") == null ? 0 : (Integer) row.get("ct_ratio"));
          _dtrdata.setPole_code(String.valueOf(row.get("pole_code")));
          _dtrdata.setSub_station_code(String.valueOf(row.get("sub_station_code")));
          _dtrdata.setFeeder_code(feedercode);
          _dtrdata.setWkb_geometry(String.valueOf(row.get("wkb_geometry") == null ? "" : row.get("wkb_geometry")));
          _dtrdata.setParent_pole_code(String.valueOf(row.get("parent_pole_code")));
          _dtrdata.setPole_ab_switch(row.get("pole_ab_switch") == null ? 0 : (Integer) row.get("pole_ab_switch"));
          _dtrdata.setPole_type(row.get("pole_type") == null ? 0 : (Integer) row.get("pole_type"));
          _dtrdata.setSupport_structure_type(row.get("support_structure_type") == null ? 0 : (Integer) row.get("support_structure_type"));
          _dtrdata.setConductor_type(row.get("conductor_type") == null ? 0 : (Integer) row.get("conductor_type"));
          _dtrdata.setConductor_size(row.get("conductor_size") == null ? 0 : (Integer) row.get("conductor_size"));
          _dtrdata.setObjectid(String.valueOf(row.get("objectid")));
          _dtrdata.setFeeder_type(String.valueOf(row.get("feeder_type")));
          _dtrdata.setCreated_by(String.valueOf(row.get("created_by") == null ? "" : row.get("created_by")));
          _dtrdata.setCreated_datetime(String.valueOf(row.get("created_datetime") == null ? "" : row.get("created_datetime")));
          _dtrdata.setModified_by(String.valueOf(row.get("modified_by") == null ? "" : row.get("modified_by")));
          _dtrdata.setModified_datetime(String.valueOf(row.get("modified_datetime") == null ? "" : row.get("modified_datetime")));
          _dtrdata.setSurvey_type(String.valueOf(row.get("survey_type") == null ? "" : row.get("survey_type")));
          _dtrdata.setIs_modified(false);
          _dtrdata.setScheme_type(row.get("scheme_type") == null ? 0 : (Integer) row.get("scheme_type"));
          _dtrdatalist.add(_dtrdata);
        }
      }
      feederData.setDtr_11_04_kv_data(_dtrdatalist);
      sql = "select scheme_type,ogc_fid, from_shape_code, to_shape_code, sub_station_code, feeder_code,(case when st_astext(st_linemerge(wkb_geometry))='GEOMETRYCOLLECTION EMPTY' then st_astext(wkb_geometry) else st_astext(st_linemerge(wkb_geometry))end) as wkb_geometry,conductor_type,conductor_size,objectid,feeder_type,created_by,created_datetime,modified_by,modified_datetime,survey_type from electric.electric_line_oh_ug where  lower(feeder_type) = '" + feeder_type + "' and  feeder_code = trim('" + feedercode + "')";
      List<Map<String, Object>> _htelectriclinedataQueryResult = jdbcTemplateObject.queryForList(sql);
      if (_htelectriclinedataQueryResult.size() > 0) {
        for (Map row : _htelectriclinedataQueryResult) {
          RapdrpHTElectricLine _htelectriclinedata = new RapdrpHTElectricLine();
          _htelectriclinedata.setOgc_fid((Integer) row.get("ogc_fid"));
          _htelectriclinedata.setFrom_shape_code(String.valueOf(row.get("from_shape_code")));
          _htelectriclinedata.setTo_shape_code(String.valueOf(row.get("to_shape_code")));
          _htelectriclinedata.setSub_station_code(String.valueOf(row.get("sub_station_code")));
          _htelectriclinedata.setFeeder_code(String.valueOf(row.get("feeder_code")));
          _htelectriclinedata.setWkb_geometry(String.valueOf(row.get("wkb_geometry") == null ? "" : row.get("wkb_geometry")));
          _htelectriclinedata.setConductor_type(row.get("conductor_type") == null ? 0 : (Integer) row.get("conductor_type"));
          _htelectriclinedata.setConductor_size(row.get("conductor_size") == null ? 0 : (Integer) row.get("conductor_size"));
          _htelectriclinedata.setObjectid(String.valueOf(row.get("objectid")));
          _htelectriclinedata.setFeeder_type(String.valueOf(row.get("feeder_type")));
          _htelectriclinedata.setCreated_by(String.valueOf(row.get("created_by") == null ? "" : row.get("created_by")));
          _htelectriclinedata.setCreated_datetime(String.valueOf(row.get("created_datetime") == null ? "" : row.get("created_datetime")));
          _htelectriclinedata.setModified_by(String.valueOf(row.get("modified_by") == null ? "" : row.get("modified_by")));
          _htelectriclinedata.setModified_datetime(String.valueOf(row.get("modified_datetime") == null ? "" : row.get("modified_datetime")));
          _htelectriclinedata.setSurvey_type(String.valueOf(row.get("survey_type") == null ? "" : row.get("survey_type")));
          _htelectriclinedata.setIs_modified(false);
          _htelectriclinedata.setScheme_type(row.get("scheme_type") == null ? 0 : (Integer) row.get("scheme_type"));
          _htelectriclinedatalist.add(_htelectriclinedata);
        }
      }
      feederData.setHt_electric_line_data(_htelectriclinedatalist);
      sql = "select scheme_type,ogc_fid, pole_code, subtypecd as pole_type, support_structure_type, conductor_type, number_of_circuit, sub_station_code, feeder_code, st_astext(wkb_geometry) as wkb_geometry,parent_pole_code,pole_ab_switch,conductor_size,objectid,pole_number,feeder_type,created_by,created_datetime,modified_by,modified_datetime,survey_type from electric.support_structure where  lower(feeder_type) = '" + feeder_type + "' and  feeder_code = trim('" + feedercode + "')";
      List<Map<String, Object>> _pole_11_kvdataQueryResult = jdbcTemplateObject.queryForList(sql);
      if (_pole_11_kvdataQueryResult.size() > 0) {
        for (Map row : _pole_11_kvdataQueryResult) {
          RapdrpPole_11_kv _rapdrppole_11_kvdata = new RapdrpPole_11_kv();
          _rapdrppole_11_kvdata.setOgc_fid((Integer) row.get("ogc_fid"));
          _rapdrppole_11_kvdata.setPole_code(String.valueOf(row.get("pole_code")));
          _rapdrppole_11_kvdata.setPole_type(row.get("pole_type") == null ? Long.valueOf(0) : (Long) row.get("pole_type"));
          _rapdrppole_11_kvdata.setSupport_structure_type(row.get("support_structure_type") == null ? 0 : (Integer) row.get("support_structure_type"));
          _rapdrppole_11_kvdata.setConductor_type(row.get("conductor_type") == null ? 0 : (Integer) row.get("conductor_type"));
          _rapdrppole_11_kvdata.setNumber_of_circuit(row.get("number_of_circuit") == null ? 0 : (Integer) row.get("number_of_circuit"));
          _rapdrppole_11_kvdata.setSub_station_code(String.valueOf(row.get("sub_station_code")));
          _rapdrppole_11_kvdata.setFeeder_code(String.valueOf(row.get("feeder_code")));
          _rapdrppole_11_kvdata.setWkb_geometry(String.valueOf(row.get("wkb_geometry") == null ? "" : row.get("wkb_geometry")));
          _rapdrppole_11_kvdata.setParent_pole_code(String.valueOf(row.get("parent_pole_code")));
          _rapdrppole_11_kvdata.setPole_ab_switch(row.get("pole_ab_switch") == null ? 0 : (Integer) row.get("pole_ab_switch"));
          _rapdrppole_11_kvdata.setConductor_size(row.get("conductor_size") == null ? 0 : (Integer) row.get("conductor_size"));
          _rapdrppole_11_kvdata.setObjectid(String.valueOf(row.get("objectid")));
          _rapdrppole_11_kvdata.setPole_number(row.get("pole_number") == null ? 0 : (Integer) row.get("pole_number"));
          _rapdrppole_11_kvdata.setFeeder_type(String.valueOf(row.get("feeder_type")));
          _rapdrppole_11_kvdata.setCreated_by(String.valueOf(row.get("created_by") == null ? "" : row.get("created_by")));
          _rapdrppole_11_kvdata.setCreated_datetime(String.valueOf(row.get("created_datetime") == null ? "" : row.get("created_datetime")));
          _rapdrppole_11_kvdata.setModified_by(String.valueOf(row.get("modified_by") == null ? "" : row.get("modified_by")));
          _rapdrppole_11_kvdata.setModified_datetime(String.valueOf(row.get("modified_datetime") == null ? "" : row.get("modified_datetime")));
          _rapdrppole_11_kvdata.setSurvey_type(String.valueOf(row.get("survey_type") == null ? "" : row.get("survey_type")));
          _rapdrppole_11_kvdata.setIs_modified(false);
          _rapdrppole_11_kvdata.setScheme_type(row.get("scheme_type") == null ? 0 : (Integer) row.get("scheme_type"));
          _pole_11_kvdatalist.add(_rapdrppole_11_kvdata);
        }
      }
      feederData.setPole_11_kv_data(_pole_11_kvdatalist);
      feederDataList.feeder_data.add(feederData);
    } catch (Exception ex) {
      throw ex;
    }
  }

  public AppVersion getAppVersion() {
    AppVersion appversion = new AppVersion();
    appversion.ios_app_version = "0.0.0";
    appversion.android_app_version = "0.0.0";
    try {
      appversion.android_app_version = this.jdbcTemplateObject.queryForObject("select android_app_version from electric.app_version limit 1", String.class);
    } catch (Exception ex) {
      throw ex;
    }
    return appversion;
  }

  public boolean completeFeederSurvey(String feeder_code, String UserId) {
    try {
      List<Map<String, Object>> _surveyCompleteRows = jdbcTemplateObject.queryForList(" select * from electric._cs_complete_feeder_survey('" + feeder_code + "','" + UserId + "')");
      if (_surveyCompleteRows.size() > 0) {
        for (Map row : _surveyCompleteRows) {
          if ((Integer) row.get("_cs_complete_feeder_survey") != 1) {
            return false;
          }
        }
      }
    } catch (Exception ex) {
      throw ex;
    }
    return true;
  }

  public LayerDBPresetVersion GetLayerEditDBPreset(String structure_updated_on) {
    LayerDBPresetVersion dbPresetVersion = new LayerDBPresetVersion();
    List<JobLayerDBPreset> dbPreset = new ArrayList<JobLayerDBPreset>();
    List<JobMobileDDLData> dbMasterData = new ArrayList<JobMobileDDLData>();
    String table_structure_updated_on = "";
    List<Map<String, Object>> structure_updated = jdbcTemplateObject.queryForList("select table_structure_updated_on from electric.app_version where table_structure_updated_on::timestamp>'" + structure_updated_on + "'::timestamp limit 1");
    if (structure_updated.size() > 0) {
      for (Map tbl_row : structure_updated) {
        table_structure_updated_on = String.valueOf(tbl_row.get("table_structure_updated_on"));
      }
      dbPresetVersion.setTable_structure_updated_on(table_structure_updated_on);
      List<Map<String, Object>> masterData = jdbcTemplateObject.queryForList("select id,name,virtualtablename from (select id::character varying,name,virtualtablename from electric.feeder_type where virtualtablename is not null union select id::character varying,name,virtualtablename from electric.layer_dropdown_table where virtualtablename is not null union select subtypecode::character varying as id, subtype as name,entitysource as virtualtablename from electric.layer_sub_type where is_active = true)t  order by t.virtualtablename,t.name");
      if (masterData.size() > 0) {
        for (Map tbl_row : masterData) {
          JobMobileDDLData master = new JobMobileDDLData();
          master.id = String.valueOf(tbl_row.get("id"));
          master.name = String.valueOf(tbl_row.get("name"));
          master.virtualtablename = String.valueOf(tbl_row.get("virtualtablename"));
          dbMasterData.add(master);
        }
      }
      List<Map<String, Object>> layerGroupResult = jdbcTemplateObject.queryForList("SELECT layer_id, field_name, field_display_name, field_type, " +
        "data_type, (case when master_table_name = 'overhead_high_tension_electric_line_33_kv' then 'electric_line_oh_ug' else master_table_name end) as master_table_name, is_visible, is_mobile_visible, ddl_master_table_name, is_internal, virtualtablename,is_mandatory " +
        " FROM electric.db_preset where (is_delete is null or is_delete = 'false') and field_name not in ('circle_id','division_id','subdivision_id','town_id') and master_table_name not  in ('station_transformer','support_structure_11','support_structure_33','overhead_high_tension_electric_line','underground_low_tension_electric_line','underground_high_tension_electric_line_33_kv','underground_high_tension_electric_line','overhead_low_tension_electric_line') and layer_id in(select id from electric.layers where layer_status = true and (group_id = 4 or group_id = 2)) order by layer_id,field_sequence,is_visible");
      if (layerGroupResult.size() > 0) {
        for (Map tbl_row : layerGroupResult) {
          JobLayerDBPreset preset = new JobLayerDBPreset();
          preset.layer_id = Integer.parseInt(String.valueOf(tbl_row.get("layer_id")));
          preset.field_name = String.valueOf(tbl_row.get("field_name"));
          preset.field_display_name = String.valueOf(tbl_row.get("field_display_name"));
          preset.field_type = String.valueOf(tbl_row.get("field_type"));
          preset.data_type = String.valueOf(tbl_row.get("data_type"));
          preset.master_table_name = String.valueOf(tbl_row.get("master_table_name"));
          preset.is_mandatory = tbl_row.get("is_mandatory") == null ? false : (boolean) tbl_row.get("is_mandatory");
          preset.is_visible = tbl_row.get("is_visible") == null ? false : (boolean) tbl_row.get("is_visible");
          preset.is_mobile_visible = tbl_row.get("is_mobile_visible") == null ? false : (boolean) tbl_row.get("is_mobile_visible");
          preset.ddl_master_table_name = String.valueOf(tbl_row.get("ddl_master_table_name") == null ? "" : tbl_row.get("ddl_master_table_name"));
          preset.is_internal = tbl_row.get("is_internal") == null ? false : (boolean) tbl_row.get("is_internal");
          preset.virtualtablename = String.valueOf(tbl_row.get("virtualtablename") == null ? "" : tbl_row.get("virtualtablename"));
          preset.setAssigned_value("");
          preset.setTemp_assigned_value("");
          if (preset.virtualtablename.trim() != "") {
            List<JobMobileDDLData> mData = dbMasterData.stream().filter(item -> item.virtualtablename.trim().equalsIgnoreCase(preset.virtualtablename.trim())).collect(Collectors.toList());
            if (mData.size() > 0) {
              preset.setDdlMasterValues(mData);
            } else {
              preset.setDdlMasterValues(new ArrayStack<>());
            }
          }
          dbPreset.add(preset);
        }
      }
      dbPresetVersion.setLayerDBPresetList(dbPreset);
    }
    return dbPresetVersion;
  }

  public List<String> GetTableQuery() {
    List<String> tableQuery = new ArrayList<>();
    QueryFields _field = null;
    Integer layerId = 0;
    String tableName = "";
    try {
      List<Map<String, Object>> _tables = jdbcTemplateObject.queryForList(" select distinct layer_id, master_table_name from electric.db_preset where  is_delete = false and is_mobile_visible = true and layer_id in (select id from electric.layers where layer_status = true and group_id in (2,4));");
      if (_tables.size() > 0) {
        for (Map tbl_row : _tables) {
          layerId = tbl_row.get("layer_id") == null ? 0 : (Integer) tbl_row.get("layer_id");
          tableName = tbl_row.get("master_table_name") == null ? "" : String.valueOf(tbl_row.get("master_table_name"));
          if (tableName.equalsIgnoreCase("underground_low_tension_electric_line") || tableName.equalsIgnoreCase("overhead_high_tension_electric_line") || tableName.equalsIgnoreCase("overhead_low_tension_electric_line") || tableName.equalsIgnoreCase("underground_high_tension_electric_line") || tableName.equalsIgnoreCase("underground_high_tension_electric_line_33_kv") || tableName.equalsIgnoreCase("overhead_high_tension_electric_line_33_kv")) {
            tableName = "electric_line_oh_ug";
          } else if (tableName.equalsIgnoreCase("support_structure") || tableName.equalsIgnoreCase("support_structure_11") || tableName.equalsIgnoreCase("support_structure_33")) {
            tableName = "support_structure";
          }
          List<String> column = new ArrayList<>();
          List<Map<String, Object>> _tableFieldRows = jdbcTemplateObject.queryForList(" select field_name, data_type from electric.db_preset where  is_delete = false and is_mobile_visible = true and layer_id  = " + layerId + ";");
          if (_tableFieldRows.size() > 0) {
            _field = new QueryFields();
            for (Map row : _tableFieldRows) {
              _field.setField_name(String.valueOf(row.get("field_name") == null ? "" : row.get("field_name")));
              _field.setData_type(String.valueOf(row.get("data_type") == null ? "" : row.get("data_type")));
              if (_field.getData_type().equalsIgnoreCase("double precision") || _field.getData_type().equalsIgnoreCase("numeric")) {
                column.add(_field.getField_name() + " numeric null ");
              } else if (_field.getData_type().equalsIgnoreCase("integer")) {
                column.add(_field.getField_name() + " integer null ");
              } else if (_field.getData_type().equalsIgnoreCase("character varying") || _field.getData_type().equalsIgnoreCase("date") || _field.getData_type().equalsIgnoreCase("geometry")) {
                column.add(_field.getField_name() + " text null ");
              }
            }
            tableQuery.add(" drop table if exists " + tableName + "; create table if not exists " + tableName + "(" + String.join(",", column) + ");");
          }
        }
      }
    } catch (Exception ex) {
      throw ex;
    }
    return tableQuery;
  }

  public MobileJobMasterList GetJobsLayerData(MobileJobMasterList job) throws JsonProcessingException {
    List<String> fdrSSList = new LinkedList<String>(Arrays.asList(job.getFeeder_substation_codes().split(",")));
    String feeder_ss = fdrSSList.stream().collect(Collectors.joining("','", "'", "'"));
    List<String> display_ss_codes = new LinkedList<String>();
    if (!job.getCode_of_features().getCode_of_33_11_kv_substation().equalsIgnoreCase("")) {
      display_ss_codes.add(job.getCode_of_features().getCode_of_33_11_kv_substation());
    }
    if (!job.getCode_of_features().getCode_of_ehv_substation().equalsIgnoreCase("")) {
      display_ss_codes.add(job.getCode_of_features().getCode_of_ehv_substation());
    }
    if (!job.getCode_of_features().getBifurcation_code_of_33_11_kv_substation().equalsIgnoreCase("")) {
      display_ss_codes.add(job.getCode_of_features().getBifurcation_code_of_33_11_kv_substation());
    }
    if (!job.getCode_of_features().getBifurcation_code_of_ehv_substation().equalsIgnoreCase("")) {
      display_ss_codes.add(job.getCode_of_features().getBifurcation_code_of_ehv_substation());
    }
    String _ss_codes = display_ss_codes.stream().collect(Collectors.joining("','", "'", "'"));
    if (job.getTask_type().equalsIgnoreCase("FEEDER")) {
      List<Map<String, Object>> _dtr_unique_code = jdbcTemplateObject.queryForList("select dtr_unique_code from electric.job_distribution_transformer where jobid = '" + job.getJobid() + "' and feeder_code in(" + feeder_ss + ")");
      if (_dtr_unique_code.size() > 0) {
        List<String> _shape = new ArrayList<String>();
        for (Map _tbl_row : _dtr_unique_code) {
          String code = _tbl_row.get("dtr_unique_code") == null ? "" : String.valueOf(_tbl_row.get("dtr_unique_code"));
          if (!code.equalsIgnoreCase("")) {
            fdrSSList.add(code);
          }
        }
        fdrSSList = new ArrayList(new HashSet(fdrSSList));
        feeder_ss = fdrSSList.stream().collect(Collectors.joining("','", "'", "'"));
      }
    }
    for (JobLookupTables table : job.getLookup_tables()) {
      String _feeder_ss_code = "";
      String query = "";
      String Column = table.getShape_properties().replace("wkb_geometry","st_asgeojson(wkb_geometry)::json as wkb_geometry");
      if (job.getTask_type().equalsIgnoreCase("FEEDER")) {
        if (job.code_of_features.getIs_bifurcation().equalsIgnoreCase("1") || job.code_of_features.getIs_bifurcation_bay().equalsIgnoreCase("1")) {
          query = "select row_to_json(mtbl) as shape_json from (select " + Column + " from " + table.getTable_name() + " where " + table.getTable_name() + ".jobid = '" + job.getJobid() + "') as mtbl";
        } else {
          if (table.getTable_name().equalsIgnoreCase("electric.job_electric_station")) {
            query = "select row_to_json(mtbl) as shape_json from (select " + Column + " from " + table.getTable_name() + " where " + table.getTable_name() + ".jobid = '" + job.getJobid() + "'  and " + table.getTable_name() + ".sub_station_code in(" + _ss_codes + ")) as mtbl";
          } else if (table.getTable_name().equalsIgnoreCase("electric.job_electric_line_oh_ug") ||
            table.getTable_name().equalsIgnoreCase("electric.job_consumer") ||
            table.getTable_name().equalsIgnoreCase("electric.job_electric_line_oh_ug_consumer")) {
            query = "select row_to_json(mtbl) as shape_json from (select " + Column + " from " + table.getTable_name() + " where " + table.getTable_name() + ".jobid = '" + job.getJobid() + "' and case when groupid is null then " + table.getTable_name() + ".feeder_code in(" + feeder_ss + ") else groupid='" + job.getGroupid() + "' end) as mtbl";
          } else if(table.getTable_name().equalsIgnoreCase("electric.job_support_structure")){
            if(table.getFeeder_ss_type().equalsIgnoreCase("LTKV")){
              query = "select row_to_json(mtbl) as shape_json from (select " + Column + " from " + table.getTable_name() + " where " + table.getTable_name() + ".jobid = '" + job.getJobid() + "') as mtbl";
            }else{
              query = "select row_to_json(mtbl) as shape_json from (select " + Column + " from " + table.getTable_name() + " where " + table.getTable_name() + ".jobid = '" + job.getJobid() + "' and case when groupid is null then " + table.getTable_name() + ".feeder_code in(" + feeder_ss + ") else groupid='" + job.getGroupid() + "' end) as mtbl";
            }
          }
          else if(table.getTable_name().equalsIgnoreCase("electric.job_distribution_transformer")){
            if(table.getFeeder_ss_type().equalsIgnoreCase("LTKV")){
              query = "select row_to_json(mtbl) as shape_json from (select " + Column + " from " + table.getTable_name() + " where " + table.getTable_name() + ".jobid = '" + job.getJobid() + "') as mtbl";
            }else{
              query = "select row_to_json(mtbl) as shape_json from (select " + Column + " from " + table.getTable_name() + " where " + table.getTable_name() + ".jobid = '" + job.getJobid() + "' and case when groupid is null then " + table.getTable_name() + ".feeder_code in(" + feeder_ss + ") else groupid='" + job.getGroupid() + "' end) as mtbl";
            }
          }
        }
      } else if (job.getTask_type().equalsIgnoreCase("SUBSTATION")) {


        if (job.code_of_features.nature_of_job.equals("ADD_SS")) {
          if (table.getTable_name().equalsIgnoreCase("electric.job_electric_line_oh_ug")) {
            query = "select row_to_json(mtbl) as shape_json from (select " + Column + " from " + table.getTable_name() + " where " + table.getTable_name() + ".jobid = '" + job.getJobid() + "' and case when groupid is null then " + table.getTable_name() + ".sub_station_code in(" + feeder_ss + ") else groupid='" + job.getGroupid() + "' end) as mtbl";
          } else if (!table.getTable_name().equalsIgnoreCase("electric.job_distribution_transformer") && !table.getTable_name().equalsIgnoreCase("electric.job_support_structure")) {
            if (table.getTable_name().equals("electric.job_electric_station")) {
              query = "select row_to_json(mtbl) as shape_json from (select " + Column + " from " + table.getTable_name() + " where " + table.getTable_name() + ".jobid = '" + job.getJobid() + "' and " + table.getTable_name() + ".sub_station_code in(" + feeder_ss + ") ) as mtbl";
            } else {
              query = "select row_to_json(mtbl) as shape_json from (select " + Column + " from " + table.getTable_name() + " where " + table.getTable_name() + ".jobid = '" + job.getJobid() + "' and case when groupid is null then " + table.getTable_name() + ".sub_station_code in(" + feeder_ss + ") else groupid='" + job.getGroupid() + "' end) as mtbl";
            }
          }
        } else {
          if (table.getTable_name().equalsIgnoreCase("electric.job_electric_line_oh_ug")) {
            query = "select row_to_json(mtbl) as shape_json from (select " + Column + " from " + table.getTable_name() + " where is_inside_substation = true and " + table.getTable_name() + ".jobid = '" + job.getJobid() + "' and case when groupid is null then " + table.getTable_name() + ".sub_station_code in(" + feeder_ss + ") else groupid='" + job.getGroupid() + "' end) as mtbl";
          } else if (!table.getTable_name().equalsIgnoreCase("electric.job_distribution_transformer") && !table.getTable_name().equalsIgnoreCase("electric.job_support_structure")) {
            query = "select row_to_json(mtbl) as shape_json from (select " + Column + " from " + table.getTable_name() + " where " + table.getTable_name() + ".jobid = '" + job.getJobid() + "' and case when groupid is null then " + table.getTable_name() + ".sub_station_code in(" + feeder_ss + ") else groupid='" + job.getGroupid() + "' end) as mtbl";
          }
        }

      }
      if (!query.equalsIgnoreCase("")) {
        List<Map<String, Object>> _shape_json = jdbcTemplateObject.queryForList(query);
        if (_shape_json.size() > 0) {
          List<String> _shape = new ArrayList<String>();
          for (Map _tbl_row : _shape_json) {
            _shape.add(_tbl_row.get("shape_json") == null ? "" : String.valueOf(_tbl_row.get("shape_json")));
          }
          table.setShape_json(_shape);
        }
      }
    }
    return job;
  }

  public MobileJobMasterList GetJobsLayerDataWeb(MobileJobMasterList job) throws JsonProcessingException {
    for (JobLookupTables table : job.getLookup_tables()) {
      String _feeder_ss_code = "";
      String query = "";
      String Column = table.getShape_properties().replace("wkb_geometry","st_asgeojson(wkb_geometry)::json as wkb_geometry");
      query = "select row_to_json(mtbl) as shape_json from (select " + Column + " from " + table.getTable_name() + " where " + table.getTable_name() + ".jobid = '" + job.getJobid() + "') as mtbl";

      List<Map<String, Object>> _shape_json = jdbcTemplateObject.queryForList(query);
      if (_shape_json.size() > 0) {
        List<String> _shape = new ArrayList<String>();
        for (Map _tbl_row : _shape_json) {
          _shape.add(_tbl_row.get("shape_json") == null ? "" : String.valueOf(_tbl_row.get("shape_json")));
        }
        table.setShape_json(_shape);
      }
    }
    return job;
  }

  public boolean SaveJobLayerData(JsonLayerData _layerData) throws JsonProcessingException, SQLException, JSONException, ParseException {
    try {
      Calendar cal = Calendar.getInstance();
      Date date=cal.getTime();
      SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
      String formattedDate=dateFormat.format(date);
      if(dateFormat.parse(formattedDate).before(dateFormat.parse(_layerData.assign_end_date))  ||  dateFormat.parse(formattedDate).equals(dateFormat.parse(_layerData.assign_end_date))    ) {
        List<String> sqlQuery = new ArrayList<>();
        List<String> insertQuery = new ArrayList<>();
        List<String> insertValueQuery = new ArrayList<>();
        Set<String> tables = new HashSet<String>();
        List<String> fdrSSList = new LinkedList<String>(Arrays.asList(_layerData.getFeeder_substation_codes().split(",")));
        for (DTRFeeder record : _layerData.dtr_feeder_code) {
          if (!record.getDtr_unique_code().equalsIgnoreCase("")) {
            fdrSSList.add(record.getDtr_unique_code());
          }
        }
        String feeder_ss = fdrSSList.stream().collect(Collectors.joining("','", "'", "'"));
        for (layerData record : _layerData.layer_data) {
          tables.add(record.getLayer_table());
        }
        for (String table : tables) {
          insertQuery = new ArrayList<>();
          insertValueQuery = new ArrayList<>();
          if (table.equalsIgnoreCase("electric.job_station_transformer")
            || table.equalsIgnoreCase("electric.job_miscnetworkfeature")
            || table.equalsIgnoreCase("electric.job_primary_meter")
            || table.equalsIgnoreCase("electric.job_bus_bar")
            || table.equalsIgnoreCase("electric.job_relay")
            || table.equalsIgnoreCase("electric.job_switch")
            || table.equalsIgnoreCase("electric.job_substation_boundary")
            || table.equalsIgnoreCase("electric.job_ctpt")
            || table.equalsIgnoreCase("electric.job_dynamicprotectivedevice")
            || table.equalsIgnoreCase("electric.job_hvtransformer")
            || table.equalsIgnoreCase("electric.job_substation_line")
            || table.equalsIgnoreCase("electric.job_electric_station")
            || table.equalsIgnoreCase("electric.job_pf_correcting_equipment")) {
            sqlQuery.add("delete from " + table + " where jobid=" + _layerData.getJobid());
          } else {
            if (_layerData.getIs_bifurcation_job().equalsIgnoreCase("true")) {
              sqlQuery.add("delete from " + table + " where jobid=" + _layerData.getJobid() + "");
              sqlQuery.add("delete from " + table + " where groupid='" + _layerData.getGroupid() + "' and jobid=" + _layerData.getJobid() + "");
            } else {
              sqlQuery.add("delete from " + table + " where jobid=" + _layerData.getJobid() + " and feeder_code in(" + feeder_ss + ")");
              sqlQuery.add("delete from " + table + " where groupid='" + _layerData.getGroupid() + "' and jobid=" + _layerData.getJobid() + " and feeder_code in(" + feeder_ss + ")");
            }
          }
          List<layerData> tableData = _layerData.layer_data.stream().filter(item -> item.getLayer_table().equalsIgnoreCase(table)).collect(Collectors.toList());
          List<LayerDBPreset> dbPreset = new ArrayList<LayerDBPreset>();
          List<String> columns = new ArrayList<>();
          JSONObject jsonObject = new JSONObject(tableData.get(0).getJson());
          for (Iterator it = jsonObject.keys(); it.hasNext(); ) {
            Object keyObject = it.next();
            columns.add("'" + (String) keyObject + "'");
          }
          String _mapped_table = table;
          if (_mapped_table.equalsIgnoreCase("electric.job_electric_line_oh_ug")) {
            _mapped_table = "electric.job_overhead_low_tension_electric_line";
          }
          List<Map<String, Object>> _dbpreset = jdbcTemplateObject.queryForList("select field_name,lower(data_type) as data_type from electric.db_preset where field_name in(" + String.join(",", columns) + ") and field_name !='wkb_geometry' and (is_delete is null or is_delete = false) and master_table_name = '" + _mapped_table.replace("electric.job_", "") + "'");
          if (_dbpreset.size() > 0) {
            insertQuery.add("insert into " + table + "(");
            List<String> sql = new ArrayList<>();
            sql.add("groupid");
            for (Map preset : _dbpreset) {
              if (!String.valueOf(preset.get("field_name")).equalsIgnoreCase("is_inside_substation")) {
                sql.add(String.valueOf(preset.get("field_name")));
              }
            }
            sql.add("wkb_geometry");
            insertQuery.add(String.join(",", sql));
            insertQuery.add(")values");
            for (layerData _layer_data : tableData) {

              sql = new ArrayList<>();
              if (!_layerData.task_type.equals("SUBSTATION")) {
                if (!_mapped_table.equals("electric.job_electric_station")) {
                  sql.add("'" + _layerData.getGroupid() + "'");
                } else {
                  sql.add("(select groupid from electric.job_task_user_permission where task_type='SUBSTATION' and jobid= " + _layerData.getJobid() + ")");
                }
              }else {
                sql.add("'" + _layerData.getGroupid() + "'");
              }
              jsonObject = new JSONObject(_layer_data.getJson());
              for (Map preset : _dbpreset) {
                String key = String.valueOf(preset.get("field_name"));
                String value = String.valueOf(jsonObject.get(key));
                String data_type = String.valueOf(preset.get("data_type"));
                if (value.trim().equalsIgnoreCase("null")) {
                  value = "";
                }
                value = value.replaceAll("'", "\"");
                if (data_type.equalsIgnoreCase("character varying")) {
                  sql.add("'" + value + "'");
                } else if (data_type.equalsIgnoreCase("date")) {
                  sql.add(value.equalsIgnoreCase("") ? "null" : "'" + value + "'");
                } else if (data_type.equalsIgnoreCase("integer") || data_type.equalsIgnoreCase("numeric") || data_type.equalsIgnoreCase("double precision")) {
                  sql.add(value.equalsIgnoreCase("") ? "null" : value);
                } else {
                  String x = "";
                }
              }
              sql.add("ST_GeomFromGeoJSON('" + String.valueOf(jsonObject.get("wkb_geometry")) + "'))");
              insertValueQuery.add("(".concat(String.join(",", sql)));
            }
            sqlQuery.add(String.join("", insertQuery).concat(String.join(",", insertValueQuery)));
          }
        }
        for (deletedShapes record : _layerData.getDeleted_shapes()) {
          sqlQuery.add("insert into electric.deleted_job_shapes(job_id, objectid, layer_table) values( '" + record.getJob_id() + "', '" + record.getObjectid() + "', '" + record.getLayer_table().replace("job_", "") + "')");
        }
        sqlQuery.add("update electric.job_master set last_pole_code='"+_layerData.last_pole_code+"',last_pole_child='"+_layerData.last_pole_child+"' where id="+_layerData.jobid);
        for (String sql : sqlQuery) {
          Connection jobCon = DriverManager.getConnection(this.url, this.username, this.password);
          Statement stmt = jobCon.createStatement();
          jobCon.setAutoCommit(false);
          stmt.addBatch(sql);
          stmt.executeBatch();
          jobCon.commit();
        }
        if (_layerData.isIs_completed() == true) {
          jdbcTemplateObject.execute("update electric.job_task_user_permission set mobile_upload_date = to_char(now(), 'dd/mm/yyyy hh12:mi:ss PM'), is_task_completed = true where jobid=" + _layerData.getJobid() + " and feeder_substation_codes ='" + _layerData.getFeeder_substation_codes() + "'");
          jdbcTemplateObject.execute("update electric.job_master set mobile_upload_date = to_char(now(), 'dd/mm/yyyy hh12:mi:ss PM'),jobstatus = (case when exists(select 'Y' from electric.job_task_user_permission where jobid =" + _layerData.getJobid() + " and is_task_completed = false) then 1 else 5 end) where id=" + _layerData.getJobid());
        } else {
          jdbcTemplateObject.execute("update electric.job_task_user_permission set mobile_upload_date = to_char(now(), 'dd/mm/yyyy hh12:mi:ss PM') where jobid=" + _layerData.getJobid() + " and feeder_substation_codes ='" + _layerData.getFeeder_substation_codes() + "'");
          jdbcTemplateObject.execute("update electric.job_master set mobile_upload_date = to_char(now(), 'dd/mm/yyyy hh12:mi:ss PM'),jobstatus = 1 where id=" + _layerData.getJobid());
        }
        return true;
      }else{
        return false;
      }
    } catch (JSONException | SQLException | ParseException err) {
      throw err;
    } finally {
      try {
        jdbcTemplateObject.execute("select * from electric._update_job_sor_data(" + Integer.parseInt(_layerData.getJobid()) + ")");
      } catch (Exception err) {
        throw err;
      }
    }

  }

  public boolean SaveJobLayerDataWeb(JsonLayerData _layerData) throws JsonProcessingException, SQLException, JSONException {
    try {
      List<String> sqlQuery = new ArrayList<>();
      List<String> insertQuery = new ArrayList<>();
      List<String> insertValueQuery = new ArrayList<>();
      Set<String> tables = new HashSet<String>();
      for (layerData record : _layerData.layer_data) {
        tables.add(record.getLayer_table());
      }
      for (String table : tables) {
        insertQuery = new ArrayList<>();
        insertValueQuery = new ArrayList<>();
        sqlQuery.add("delete from " + table + " where jobid=" + _layerData.getJobid());
        List<layerData> tableData = _layerData.layer_data.stream().filter(item -> item.getLayer_table().equalsIgnoreCase(table)).collect(Collectors.toList());
        List<LayerDBPreset> dbPreset = new ArrayList<LayerDBPreset>();
        List<String> columns = new ArrayList<>();
        JSONObject jsonObject = new JSONObject(tableData.get(0).getJson());
        for (Iterator it = jsonObject.keys(); it.hasNext(); ) {
          Object keyObject = it.next();
          columns.add("'" + (String) keyObject + "'");
        }
        String _mapped_table = table;
        if (_mapped_table.equalsIgnoreCase("electric.job_electric_line_oh_ug")) {
          _mapped_table = "electric.job_overhead_low_tension_electric_line";
        }
        List<Map<String, Object>> _dbpreset = jdbcTemplateObject.queryForList("select field_name,lower(data_type) as data_type from electric.db_preset where field_name in(" + String.join(",", columns) + ") and field_name !='wkb_geometry' and (is_delete is null or is_delete = false) and master_table_name = '" + _mapped_table.replace("electric.job_", "") + "'");
        if (_dbpreset.size() > 0) {
          insertQuery.add("insert into " + table + "(");
          List<String> sql = new ArrayList<>();
          for (Map preset : _dbpreset) {
            sql.add(String.valueOf(preset.get("field_name")));
          }
          sql.add("wkb_geometry");
          insertQuery.add(String.join(",", sql));
          insertQuery.add(")values");
          for (layerData _layer_data : tableData) {
            sql = new ArrayList<>();
            jsonObject = new JSONObject(_layer_data.getJson());
            for (Map preset : _dbpreset) {
              String key = String.valueOf(preset.get("field_name"));
              String value = String.valueOf(jsonObject.get(key));
              String data_type = String.valueOf(preset.get("data_type"));
              if (value.trim().equalsIgnoreCase("null")) {
                value = "";
              }
              value = value.replaceAll("'", "\"");
              if (data_type.equalsIgnoreCase("character varying")) {
                sql.add("'" + value + "'");
              } else if (data_type.equalsIgnoreCase("date")) {
                sql.add(value.equalsIgnoreCase("") ? "null" : "'" + value + "'");
              } else if (data_type.equalsIgnoreCase("integer") || data_type.equalsIgnoreCase("numeric") || data_type.equalsIgnoreCase("double precision") || data_type.equalsIgnoreCase("boolean")) {
                sql.add(value.equalsIgnoreCase("") ? "null" : value);
              } else {
                String x = "";
              }
            }
            sql.add("ST_GeomFromGeoJSON('" + String.valueOf(jsonObject.get("wkb_geometry")) + "'))");
            insertValueQuery.add("(".concat(String.join(",", sql)));
          }
          sqlQuery.add(String.join("", insertQuery).concat(String.join(",", insertValueQuery)));
        }
      }
      for (deletedShapes record : _layerData.getDeleted_shapes()) {
        sqlQuery.add("insert into electric.deleted_job_shapes(job_id, objectid, layer_table) values( '" + record.getJob_id() + "', '" + record.getObjectid() + "', '" + record.getLayer_table().replace("job_", "") + "')");
      }
      for (String sql : sqlQuery) {
        jdbcTemplateObject.execute(sql);
      }
      if (_layerData.isIs_completed() == true) {
        jdbcTemplateObject.execute("update electric.job_master set mobile_upload_date = to_char(now(), 'dd/mm/yyyy hh12:mi:ss PM'),jobstatus = 5 where id=" + _layerData.getJobid());
      } else {
        jdbcTemplateObject.execute("update electric.job_master set mobile_upload_date = to_char(now(), 'dd/mm/yyyy hh12:mi:ss PM'),jobstatus = 1 where id=" + _layerData.getJobid());
      }
    } catch (JSONException err) {
      throw err;
    } finally {
      try {
        jdbcTemplateObject.execute("select * from electric._update_job_sor_data(" + Integer.parseInt(_layerData.getJobid()) + ")");
      } catch (Exception err) {
        throw err;
      }
    }
    return true;
  }

  public List<MobileJobMasterList> GetAssignedJobs(String username) throws JsonProcessingException {
    List<MobileJobMasterList> jobMasterList = new ArrayList<>();
    MobileJobMasterList _job = null;
    Integer JobId = 0;
    String tableName = "";
    String feeder_substation_name = "";
    String feeder_substation_code = "";
    String task_type = "";
    String groupid = "";
    try {
      List<Map<String, Object>> _user_job_permission = jdbcTemplateObject.queryForList("select jobid,task_type,feeder_substation_codes, username, startdate, enddate,assigned_date,(select job_get_feeder_ss_name_by_code from electric.job_get_feeder_ss_name_by_code(feeder_substation_codes,task_type,(select code_of_features from electric.job_master where id = jobid limit 1))) as feeder_substation_name,groupid from electric.job_task_user_permission where username ='" + username + "' and is_task_completed = false;");
      if (_user_job_permission.size() > 0) {
        for (Map permission_tbl_row : _user_job_permission) {
          JobId = permission_tbl_row.get("jobid") == null ? 0 : (Integer) permission_tbl_row.get("jobid");
          feeder_substation_name = permission_tbl_row.get("feeder_substation_name") == null ? "" : String.valueOf(permission_tbl_row.get("feeder_substation_name"));
          feeder_substation_code = permission_tbl_row.get("feeder_substation_codes") == null ? "" : String.valueOf(permission_tbl_row.get("feeder_substation_codes"));
          task_type = permission_tbl_row.get("task_type") == null ? "" : String.valueOf(permission_tbl_row.get("task_type"));
          groupid = permission_tbl_row.get("groupid") == null ? "" : String.valueOf(permission_tbl_row.get("groupid"));
          List<Map<String, Object>> _job_list = jdbcTemplateObject.queryForList("select scheme_type,nature_of_job, name, description, circlecode, divisioncode, subdivisioncode,startdate, enddate, jobtype,(select jt.jobtype from electric.job_type jt where jt.jobtypeid = jm.jobtype::integer limit 1) as jobtype_name, job_number, code_of_features,name_of_tables,last_pole_code,last_pole_child from electric.job_master jm where id=" + Integer.valueOf(JobId) + " and isdeleted = false and jobstatus!=3 and jobstatus!=5 and jobstatus!=6;");
          if (_job_list.size() > 0) {
            for (Map job_tbl_row : _job_list) {
              String nature_of_job = job_tbl_row.get("nature_of_job") == null ? "" : String.valueOf(job_tbl_row.get("nature_of_job"));
              if (!nature_of_job.equalsIgnoreCase("AUG_LINE") && !nature_of_job.equalsIgnoreCase("AUG_PTR") && !nature_of_job.equalsIgnoreCase("AUG_DTR")) {
                //if (!nature_of_job.equalsIgnoreCase("AUG_LINE") && !nature_of_job.equalsIgnoreCase("AUG_PTR") && !nature_of_job.equalsIgnoreCase("AUG_DTR") && (!nature_of_job.equals("ADD_SS") || !task_type.equals("SUBSTATION")) ) {
                _job = new MobileJobMasterList();
                _job.jobid = String.valueOf(JobId);
                _job.groupid = groupid;
                _job.nature_of_job = nature_of_job;
                _job.name = feeder_substation_name.equalsIgnoreCase("") ? job_tbl_row.get("name") == null ? "" : String.valueOf(job_tbl_row.get("name")) : feeder_substation_name.concat(" || ").concat(job_tbl_row.get("name") == null ? "" : String.valueOf(job_tbl_row.get("name")));
                _job.description = job_tbl_row.get("description") == null ? "" : String.valueOf(job_tbl_row.get("description"));
                _job.circlecode = job_tbl_row.get("circlecode") == null ? "" : String.valueOf(job_tbl_row.get("circlecode"));
                _job.divisioncode = job_tbl_row.get("divisioncode") == null ? "" : String.valueOf(job_tbl_row.get("divisioncode"));
                _job.dccode = job_tbl_row.get("subdivisioncode") == null ? "" : String.valueOf(job_tbl_row.get("subdivisioncode"));
                _job.startdate = job_tbl_row.get("startdate") == null ? "" : String.valueOf(job_tbl_row.get("startdate"));
                _job.enddate = job_tbl_row.get("enddate") == null ? "" : String.valueOf(job_tbl_row.get("enddate"));
                _job.jobtype = job_tbl_row.get("jobtype") == null ? "" : String.valueOf(job_tbl_row.get("jobtype"));
                _job.jobtype_name = job_tbl_row.get("jobtype_name") == null ? "" : String.valueOf(job_tbl_row.get("jobtype_name"));
                _job.job_number = job_tbl_row.get("job_number") == null ? "" : String.valueOf(job_tbl_row.get("job_number"));
                _job.scheme_type = job_tbl_row.get("scheme_type") == null || job_tbl_row.get("scheme_type").equals("") ? 0 : (Integer) job_tbl_row.get("scheme_type");
                _job.last_pole_code = job_tbl_row.get("last_pole_code") == null ? "" : String.valueOf(job_tbl_row.get("last_pole_code"));
                _job.last_pole_child = job_tbl_row.get("last_pole_child") == null ? "" : String.valueOf(job_tbl_row.get("last_pole_child"));
                _job.setFeeder_substation_codes(feeder_substation_code);
                _job.setTask_type(task_type);
                ObjectMapper objectMapper = new ObjectMapper();
                String json = job_tbl_row.get("code_of_features") == null ? "" : String.valueOf(job_tbl_row.get("code_of_features"));
                String table = job_tbl_row.get("name_of_tables") == null ? "" : String.valueOf(job_tbl_row.get("name_of_tables"));
                List<String> name_of_tables = new ArrayList<String>(Arrays.asList(table.split(";")));
                _job.setTask_instructions(_job.description);
                if (!isNullOrEmpty(json)) {
                  CodeOfFeatures festure = objectMapper.readValue(json, CodeOfFeatures.class);
                  _job.code_of_features = festure;
                } else {
                  _job.code_of_features = null;
                }
                //1 =>11KV,  2=>33KV,  3 =>ltKV, 4=>SS
                for (ComplexJson cJson : _job.code_of_features.getComplex_list()) {
                  if (task_type.equalsIgnoreCase("FEEDER")) {
                    if (cJson.getType().equals(1) && cJson.getCode().equalsIgnoreCase(feeder_substation_code)) {
                      _job.code_of_features.setCode_of_11_kv_feeder(cJson.getCode());
                      _job.code_of_features.setName_of_11_kv_feeder(cJson.getName());
                      if (!cJson.getSs_name().equalsIgnoreCase("")) {
                        if (cJson.getSs_type().equalsIgnoreCase("33KVSS")) {
                          _job.code_of_features.setCode_of_33_11_kv_substation(cJson.getSs_code());
                          _job.code_of_features.setName_of_33_11_kv_substation(cJson.getSs_name());
                        } else {
                          _job.code_of_features.setCode_of_ehv_substation(cJson.getSs_code());
                          _job.code_of_features.setName_of_ehv_substation(cJson.getSs_name());
                        }
                      }
                    }
                    if (cJson.getType().equals(2) && cJson.getCode().equalsIgnoreCase(feeder_substation_code)) {
                      _job.code_of_features.setCode_of_33_kv_feeder(cJson.getCode());
                      _job.code_of_features.setName_of_33_kv_feeder(cJson.getName());
                      if (!cJson.getSs_name().equalsIgnoreCase("")) {
                        if (cJson.getSs_type().equalsIgnoreCase("33KVSS")) {
                          _job.code_of_features.setCode_of_33_11_kv_substation(cJson.getSs_code());
                          _job.code_of_features.setName_of_33_11_kv_substation(cJson.getSs_name());
                        } else {
                          _job.code_of_features.setCode_of_ehv_substation(cJson.getSs_code());
                          _job.code_of_features.setName_of_ehv_substation(cJson.getSs_name());
                        }
                      }
                    }
                    if (cJson.getType().equals(3) && cJson.getCode().equalsIgnoreCase(feeder_substation_code)) {
                      _job.code_of_features.setCode_of_lt_kv_feeder(cJson.getCode());
                      _job.code_of_features.setName_of_lt_kv_feeder(cJson.getName());
                      if (!cJson.getSs_name().equalsIgnoreCase("")) {
                        if (cJson.getSs_type().equalsIgnoreCase("33KVSS")) {
                          _job.code_of_features.setCode_of_33_11_kv_substation(cJson.getSs_code());
                          _job.code_of_features.setName_of_33_11_kv_substation(cJson.getSs_name());
                        } else {
                          _job.code_of_features.setCode_of_ehv_substation(cJson.getSs_code());
                          _job.code_of_features.setName_of_ehv_substation(cJson.getSs_name());
                        }
                      }
                    }

                  } else if (task_type.equalsIgnoreCase("SUBSTATION")) {
                    if (cJson.getType().equals(4) && cJson.getSs_type().equalsIgnoreCase("33KVSS") && cJson.getCode().equalsIgnoreCase(feeder_substation_code)) {
                      _job.code_of_features.setCode_of_33_11_kv_substation(cJson.getCode());
                      if (!cJson.getName().equalsIgnoreCase("")) {
                        _job.code_of_features.setName_of_33_11_kv_substation(cJson.getName());
                      }
                    } else if (cJson.getType().equals(4) && cJson.getCode().equalsIgnoreCase(feeder_substation_code)) {
                      _job.code_of_features.setCode_of_ehv_substation(cJson.getCode());
                      if (!cJson.getName().equalsIgnoreCase("")) {
                        _job.code_of_features.setName_of_ehv_substation(cJson.getName());
                      }
                    }
                  }
                }
                if (_job.jobtype.equalsIgnoreCase("1") || _job.jobtype.equalsIgnoreCase("3") || _job.jobtype.equalsIgnoreCase("4")) {
                  List<JobLookupTables> lookUp = new ArrayList<JobLookupTables>();
                  for (String _tableName : name_of_tables) {
                    lookUp.add(new JobLookupTables(getLayerName(_tableName), "electric.job_" + _tableName, "LTKV", _job.jobid));
                  }
                  _job.setLookup_tables(lookUp);
                } else if (_job.jobtype.equalsIgnoreCase("2") || _job.jobtype.equalsIgnoreCase("5") || _job.jobtype.equalsIgnoreCase("5")) {
                  List<JobLookupTables> lookUp = new ArrayList<JobLookupTables>();
                  for (String _tableName : name_of_tables) {
                    lookUp.add(new JobLookupTables(getLayerName(_tableName), "electric.job_" + _tableName, "11KV", _job.jobid));
                  }
                  _job.setLookup_tables(lookUp);
                  for (String _tableName : name_of_tables) {
                    lookUp.add(new JobLookupTables(getLayerName(_tableName), "electric.job_" + _tableName, "11KV", _job.jobid));
                  }
                  _job.setLookup_tables(lookUp);
                } else if (_job.jobtype.equalsIgnoreCase("7")) {
                } else if (_job.jobtype.equalsIgnoreCase("8")) {
                } else if (_job.jobtype.equalsIgnoreCase("9") || _job.jobtype.equalsIgnoreCase("10") || _job.jobtype.equalsIgnoreCase("12")) {
                  List<JobLookupTables> lookUp = new ArrayList<JobLookupTables>();
                  if (!_job.code_of_features.getFeeder_type().equalsIgnoreCase("")) {
                    if (_job.code_of_features.getFeeder_type().equalsIgnoreCase("2")) {
                      for (String _tableName : name_of_tables) {
                        lookUp.add(new JobLookupTables(getLayerName(_tableName), "electric.job_" + _tableName, "33KV", _job.jobid));
                      }
                      _job.setLookup_tables(lookUp);
                    } else if (_job.code_of_features.getFeeder_type().equalsIgnoreCase("1")) {
                      for (String _tableName : name_of_tables) {
                        lookUp.add(new JobLookupTables(getLayerName(_tableName), "electric.job_" + _tableName, "11KV", _job.jobid));
                      }
                      _job.setLookup_tables(lookUp);
                    } else if (_job.code_of_features.getFeeder_type().equalsIgnoreCase("3")) {
                      for (String _tableName : name_of_tables) {
                        lookUp.add(new JobLookupTables(getLayerName(_tableName), "electric.job_" + _tableName, "LTKV", _job.jobid));
                      }
                      _job.setLookup_tables(lookUp);
                    } else if (_job.code_of_features.getFeeder_type().equalsIgnoreCase("4")) {
                      if (task_type.equalsIgnoreCase("FEEDER")) {
                        if (_job.code_of_features.getMultiple_11_kv_feeders().indexOf(feeder_substation_code) > -1) {
                          _job.code_of_features.setCode_of_11_kv_feeder(feeder_substation_code);
                          _job.code_of_features.setName_of_11_kv_feeder(feeder_substation_name);
                          for (String _tableName : name_of_tables) {
                            if (_tableName.equalsIgnoreCase("distribution_transformer") ||
                              _tableName.equalsIgnoreCase("electric_line_oh_ug") ||
                              _tableName.equalsIgnoreCase("support_structure") ||
                              _tableName.equalsIgnoreCase("electric_station")) {
                              lookUp.add(new JobLookupTables(getLayerName(_tableName), "electric.job_" + _tableName, "11KV", _job.jobid));
                            }
                          }
                        } else if (_job.code_of_features.getMultiple_33_kv_feeders().indexOf(feeder_substation_code) > -1) {
                          _job.code_of_features.setCode_of_33_kv_feeder(feeder_substation_code);
                          _job.code_of_features.setName_of_33_kv_feeder(feeder_substation_name);
                          for (String _tableName : name_of_tables) {
                            if (_tableName.equalsIgnoreCase("electric_line_oh_ug") ||
                              _tableName.equalsIgnoreCase("support_structure") ||
                              _tableName.equalsIgnoreCase("electric_station")) {
                              lookUp.add(new JobLookupTables(getLayerName(_tableName), "electric.job_" + _tableName, "33KV", _job.jobid));
                            }
                          }
                        }
                      } else {
                        for (String _tableName : name_of_tables) {
                          if (!_tableName.equalsIgnoreCase("distribution_transformer") &&
                            !_tableName.equalsIgnoreCase("support_structure")) {
                            lookUp.add(new JobLookupTables(getLayerName(_tableName), "electric.job_" + _tableName, "", _job.jobid));
                          }
                        }
                      }
                      _job.setLookup_tables(lookUp);
                    }
                  }
                  if (!_job.code_of_features.getSubstation_type().equalsIgnoreCase("")) {
                    for (String _tableName : name_of_tables) {
                      lookUp.add(new JobLookupTables(getLayerName(_tableName), "electric.job_" + _tableName, "", _job.jobid));
                    }
                    _job.setLookup_tables(lookUp);
                  }
                }

                //1 =>11KV,  2=>33KV,  3 =>ltKV, 4=>SS
                if (!_job.code_of_features.getCode_of_33_kv_feeder().equalsIgnoreCase("") && _job.code_of_features.getName_of_33_kv_feeder().equalsIgnoreCase("")) {
                  List<Map<String, Object>> _feature_details = jdbcTemplateObject.queryForList("select job_get_feeder_ss_name_by_code from  electric.job_get_feeder_ss_name_by_code('" + _job.code_of_features.getCode_of_33_kv_feeder() + "','FEEDER','" + json + "')");
                  if (_feature_details.size() > 0) {
                    for (Map _row : _feature_details) {
                      _job.code_of_features.setName_of_33_kv_feeder(_row.get("job_get_feeder_ss_name_by_code") == null ? "" : String.valueOf(_row.get("job_get_feeder_ss_name_by_code")));
                    }
                  }
                }
                if (!_job.code_of_features.getCode_of_11_kv_feeder().equalsIgnoreCase("") && _job.code_of_features.getName_of_11_kv_feeder().equalsIgnoreCase("")) {
                  List<Map<String, Object>> _feature_details = jdbcTemplateObject.queryForList("select job_get_feeder_ss_name_by_code from  electric.job_get_feeder_ss_name_by_code('" + _job.code_of_features.getCode_of_11_kv_feeder() + "','FEEDER','" + json + "')");
                  if (_feature_details.size() > 0) {
                    for (Map _row : _feature_details) {
                      _job.code_of_features.setName_of_11_kv_feeder(_row.get("job_get_feeder_ss_name_by_code") == null ? "" : String.valueOf(_row.get("job_get_feeder_ss_name_by_code")));
                    }
                  }
                }
                if (!_job.code_of_features.getCode_of_lt_kv_feeder().equalsIgnoreCase("") && _job.code_of_features.getName_of_lt_kv_feeder().equalsIgnoreCase("")) {
                  List<Map<String, Object>> _feature_details = jdbcTemplateObject.queryForList("select job_get_feeder_ss_name_by_code from  electric.job_get_feeder_ss_name_by_code('" + _job.code_of_features.getCode_of_lt_kv_feeder() + "','FEEDER','" + json + "')");
                  if (_feature_details.size() > 0) {
                    for (Map _row : _feature_details) {
                      _job.code_of_features.setName_of_lt_kv_feeder(_row.get("job_get_feeder_ss_name_by_code") == null ? "" : String.valueOf(_row.get("job_get_feeder_ss_name_by_code")));
                    }
                  }
                }
                //1 =>11KV,  2=>33KV,  3 =>ltKV, 4=>SS
                if (!_job.code_of_features.getCode_of_33_11_kv_substation().equalsIgnoreCase("") && _job.code_of_features.getName_of_33_11_kv_substation().equalsIgnoreCase("")) {
                  List<Map<String, Object>> _feature_details = jdbcTemplateObject.queryForList("select job_get_feeder_ss_name_by_code from  electric.job_get_feeder_ss_name_by_code('" + _job.code_of_features.getCode_of_33_11_kv_substation() + "','SUBSTATION','" + json + "')");
                  if (_feature_details.size() > 0) {
                    for (Map _row : _feature_details) {
                      _job.code_of_features.setName_of_33_11_kv_substation(_row.get("job_get_feeder_ss_name_by_code") == null ? "" : String.valueOf(_row.get("job_get_feeder_ss_name_by_code")));
                    }
                  }
                }
                if (!_job.code_of_features.getCode_of_ehv_substation().equalsIgnoreCase("") && _job.code_of_features.getName_of_ehv_substation().equalsIgnoreCase("")) {
                  boolean is_found = false;
                  for (ComplexJson cJson : _job.code_of_features.getComplex_list()) {
                    if (cJson.getType().equals(4) && cJson.getCode().equalsIgnoreCase(_job.code_of_features.getCode_of_ehv_substation())) {
                      _job.code_of_features.setName_of_ehv_substation(cJson.getName());
                      is_found = true;
                    }
                  }
                  if (!is_found) {
                    List<Map<String, Object>> _feature_details = jdbcTemplateObject.queryForList("select job_get_feeder_ss_name_by_code from  electric.job_get_feeder_ss_name_by_code('" + _job.code_of_features.getCode_of_ehv_substation() + "','SUBSTATION','" + json + "')");
                    if (_feature_details.size() > 0) {
                      for (Map _row : _feature_details) {
                        _job.code_of_features.setName_of_ehv_substation(_row.get("job_get_feeder_ss_name_by_code") == null ? "" : String.valueOf(_row.get("job_get_feeder_ss_name_by_code")));
                      }
                    }
                  }
                }

                _job.setIs_bifurcation_job("false");
                if (_job.code_of_features.getIs_bifurcation().equalsIgnoreCase("1") || _job.code_of_features.getIs_bifurcation_bay().equalsIgnoreCase("1")) {
                  _job.setIs_bifurcation_job("true");
                  if (!_job.code_of_features.getBifurcation_code_of_33_kv_feeder().equalsIgnoreCase("") && _job.code_of_features.getBifurcation_name_of_33_kv_feeder().equalsIgnoreCase("")) {
                    List<Map<String, Object>> _feature_details = jdbcTemplateObject.queryForList("select job_get_feeder_ss_name_by_code from  electric.job_get_feeder_ss_name_by_code('" + _job.code_of_features.getBifurcation_code_of_33_kv_feeder() + "','FEEDER','" + json + "')");
                    if (_feature_details.size() > 0) {
                      for (Map _row : _feature_details) {
                        _job.code_of_features.setBifurcation_name_of_33_kv_feeder(_row.get("job_get_feeder_ss_name_by_code") == null ? "" : String.valueOf(_row.get("job_get_feeder_ss_name_by_code")));
                        _job.code_of_features.setCode_of_33_kv_feeder(_job.code_of_features.getBifurcation_code_of_33_kv_feeder());
                        _job.code_of_features.setName_of_33_kv_feeder(_job.code_of_features.getBifurcation_name_of_33_kv_feeder());
                        _job.setFeeder_substation_codes(_job.code_of_features.getBifurcation_code_of_33_kv_feeder());
                      }
                    }
                  }
                  if (!_job.code_of_features.getBifurcation_code_of_11_kv_feeder().equalsIgnoreCase("") && _job.code_of_features.getBifurcation_name_of_11_kv_feeder().equalsIgnoreCase("")) {
                    List<Map<String, Object>> _feature_details = jdbcTemplateObject.queryForList("select job_get_feeder_ss_name_by_code from  electric.job_get_feeder_ss_name_by_code('" + _job.code_of_features.getBifurcation_code_of_11_kv_feeder() + "','FEEDER','" + json + "')");
                    if (_feature_details.size() > 0) {
                      for (Map _row : _feature_details) {
                        _job.code_of_features.setBifurcation_name_of_11_kv_feeder(_row.get("job_get_feeder_ss_name_by_code") == null ? "" : String.valueOf(_row.get("job_get_feeder_ss_name_by_code")));
                        _job.code_of_features.setCode_of_11_kv_feeder(_job.code_of_features.getBifurcation_code_of_11_kv_feeder());
                        _job.code_of_features.setName_of_11_kv_feeder(_job.code_of_features.getBifurcation_name_of_11_kv_feeder());
                        _job.setFeeder_substation_codes(_job.code_of_features.getBifurcation_code_of_11_kv_feeder());
                      }
                    }
                  }
                  if (!_job.code_of_features.getBifurcation_code_of_lt_kv_feeder().equalsIgnoreCase("") && _job.code_of_features.getBifurcation_name_of_lt_kv_feeder().equalsIgnoreCase("")) {
                    List<Map<String, Object>> _feature_details = jdbcTemplateObject.queryForList("select job_get_feeder_ss_name_by_code from  electric.job_get_feeder_ss_name_by_code('" + _job.code_of_features.getBifurcation_code_of_lt_kv_feeder() + "','FEEDER','" + json + "')");
                    if (_feature_details.size() > 0) {
                      for (Map _row : _feature_details) {
                        _job.code_of_features.setBifurcation_name_of_lt_kv_feeder(_row.get("job_get_feeder_ss_name_by_code") == null ? "" : String.valueOf(_row.get("job_get_feeder_ss_name_by_code")));
                        _job.code_of_features.setCode_of_lt_kv_feeder(_job.code_of_features.getBifurcation_code_of_lt_kv_feeder());
                        _job.code_of_features.setName_of_lt_kv_feeder(_job.code_of_features.getBifurcation_name_of_lt_kv_feeder());
                        _job.setFeeder_substation_codes(_job.code_of_features.getBifurcation_code_of_lt_kv_feeder());
                      }
                    }
                  }
                  if (!_job.code_of_features.getBifurcation_code_of_33_11_kv_substation().equalsIgnoreCase("") && _job.code_of_features.getBifurcation_name_of_33_11_kv_substation().equalsIgnoreCase("")) {
                    List<Map<String, Object>> _feature_details = jdbcTemplateObject.queryForList("select job_get_feeder_ss_name_by_code from  electric.job_get_feeder_ss_name_by_code('" + _job.code_of_features.getBifurcation_code_of_33_11_kv_substation() + "','SUBSTATION','" + json + "')");
                    if (_feature_details.size() > 0) {
                      for (Map _row : _feature_details) {
                        _job.code_of_features.setBifurcation_name_of_33_11_kv_substation(_row.get("job_get_feeder_ss_name_by_code") == null ? "" : String.valueOf(_row.get("job_get_feeder_ss_name_by_code")));
                        _job.code_of_features.setCode_of_33_11_kv_substation(_job.code_of_features.getBifurcation_code_of_33_11_kv_substation());
                        _job.code_of_features.setName_of_33_11_kv_substation(_job.code_of_features.getBifurcation_name_of_33_11_kv_substation());
                      }
                    }
                  }
                  if (!_job.code_of_features.getBifurcation_code_of_ehv_substation().equalsIgnoreCase("") && _job.code_of_features.getBifurcation_name_of_ehv_substation().equalsIgnoreCase("")) {
                    List<Map<String, Object>> _feature_details = jdbcTemplateObject.queryForList("select job_get_feeder_ss_name_by_code from  electric.job_get_feeder_ss_name_by_code('" + _job.code_of_features.getBifurcation_code_of_ehv_substation() + "','SUBSTATION','" + json + "')");
                    if (_feature_details.size() > 0) {
                      for (Map _row : _feature_details) {
                        _job.code_of_features.setBifurcation_name_of_ehv_substation(_row.get("job_get_feeder_ss_name_by_code") == null ? "" : String.valueOf(_row.get("job_get_feeder_ss_name_by_code")));
                        _job.code_of_features.setCode_of_ehv_substation(_job.code_of_features.getBifurcation_code_of_ehv_substation());
                        _job.code_of_features.setName_of_ehv_substation(_job.code_of_features.getBifurcation_name_of_ehv_substation());
                      }
                    }
                  }
                }

                if (task_type.equalsIgnoreCase("FEEDER")) {
                  if (_job.code_of_features.getCode_of_33_kv_feeder().equalsIgnoreCase(feeder_substation_code)) {
                    _job.code_of_features.setFeeder_type("33KV");
                  } else if (_job.code_of_features.getCode_of_11_kv_feeder().equalsIgnoreCase(feeder_substation_code)) {
                    _job.code_of_features.setFeeder_type("11KV");
                  } else if (_job.code_of_features.getCode_of_lt_kv_feeder().equalsIgnoreCase(feeder_substation_code)) {
                    _job.code_of_features.setFeeder_type("LTKV");
                  }
                } else {
                  _job.code_of_features.setFeeder_type(_job.code_of_features.getFeeder_type_text());
                }

                jobMasterList.add(_job);
              }
            }
          }
        }
      }
    } catch (Exception ex) {
      throw ex;
    }
    return jobMasterList;
  }

  public MobileJobMasterList GetJobdetailsById(Integer JobId) throws JsonProcessingException {
    MobileJobMasterList _job = null;
    String tableName = "";
    try {
      List<Map<String, Object>> _job_list = jdbcTemplateObject.queryForList("select name, description, circlecode, divisioncode, subdivisioncode,startdate, enddate, jobtype,(select jt.jobtype from electric.job_type jt where jt.jobtypeid = jm.jobtype::integer limit 1) as jobtype_name, job_number,nature_of_job,scheme_type,project_work_name, code_of_features,name_of_tables from electric.job_master jm where id=" + Integer.valueOf(JobId) + " and isdeleted = false;");
      if (_job_list.size() > 0) {
        for (Map job_tbl_row : _job_list) {
          String nature_of_job = job_tbl_row.get("nature_of_job") == null ? "" : String.valueOf(job_tbl_row.get("nature_of_job"));

          _job = new MobileJobMasterList();
          _job.jobid = String.valueOf(JobId);
          _job.name = job_tbl_row.get("name") == null ? "" : String.valueOf(job_tbl_row.get("name"));
          _job.description = job_tbl_row.get("description") == null ? "" : String.valueOf(job_tbl_row.get("description"));
          _job.circlecode = job_tbl_row.get("circlecode") == null ? "" : String.valueOf(job_tbl_row.get("circlecode"));
          _job.divisioncode = job_tbl_row.get("divisioncode") == null ? "" : String.valueOf(job_tbl_row.get("divisioncode"));
          _job.dccode = job_tbl_row.get("subdivisioncode") == null ? "" : String.valueOf(job_tbl_row.get("subdivisioncode"));
          _job.startdate = job_tbl_row.get("startdate") == null ? "" : String.valueOf(job_tbl_row.get("startdate"));
          _job.enddate = job_tbl_row.get("enddate") == null ? "" : String.valueOf(job_tbl_row.get("enddate"));
          _job.jobtype = job_tbl_row.get("jobtype") == null ? "" : String.valueOf(job_tbl_row.get("jobtype"));
          _job.jobtype_name = job_tbl_row.get("jobtype_name") == null ? "" : String.valueOf(job_tbl_row.get("jobtype_name"));
          _job.job_number = job_tbl_row.get("job_number") == null ? "" : String.valueOf(job_tbl_row.get("job_number"));
          _job.nature_of_job = nature_of_job;
          _job.scheme_type = job_tbl_row.get("scheme_type") == null ? 0 : ((Integer) job_tbl_row.get("scheme_type"));
          _job.job_type_name = job_tbl_row.get("project_work_name") == null ? "" : String.valueOf(job_tbl_row.get("project_work_name"));
          ObjectMapper objectMapper = new ObjectMapper();
          String json = job_tbl_row.get("code_of_features") == null ? "" : String.valueOf(job_tbl_row.get("code_of_features"));
          String table = job_tbl_row.get("name_of_tables") == null ? "" : String.valueOf(job_tbl_row.get("name_of_tables"));
          List<String> name_of_tables = new ArrayList<String>(Arrays.asList(table.split(";")));
          _job.setTask_instructions("Kolkata Kolkata");
          if (!isNullOrEmpty(json)) {
            CodeOfFeatures festure = objectMapper.readValue(json, CodeOfFeatures.class);
            _job.code_of_features = festure;
          } else {
            _job.code_of_features = null;
          }
          List<JobLookupTables> lookUp = new ArrayList<JobLookupTables>();
          if (!_job.code_of_features.getFeeder_type().equalsIgnoreCase("")) {
            if (_job.code_of_features.getFeeder_type().equalsIgnoreCase("2")) {
              for (String _tableName : name_of_tables) {
                lookUp.add(new JobLookupTables(getLayerName(_tableName), "electric.job_" + _tableName, "33KV", _job.jobid));
              }
              _job.setLookup_tables(lookUp);
            } else if (_job.code_of_features.getFeeder_type().equalsIgnoreCase("1")) {
              for (String _tableName : name_of_tables) {
                lookUp.add(new JobLookupTables(getLayerName(_tableName), "electric.job_" + _tableName, "11KV", _job.jobid));
              }
              _job.setLookup_tables(lookUp);
            } else if (_job.code_of_features.getFeeder_type().equalsIgnoreCase("3")) {
              for (String _tableName : name_of_tables) {
                lookUp.add(new JobLookupTables(getLayerName(_tableName), "electric.job_" + _tableName, "LTKV", _job.jobid));
              }
              _job.setLookup_tables(lookUp);
            } else if (_job.code_of_features.getFeeder_type().equalsIgnoreCase("4")) {
              for (String _tableName : name_of_tables) {
                lookUp.add(new JobLookupTables(getLayerName(_tableName), "electric.job_" + _tableName, "33KVSS", _job.jobid));
              }
              _job.setLookup_tables(lookUp);
            }
          }
          if (!_job.code_of_features.getSubstation_type().equalsIgnoreCase("")) {
            for (String _tableName : name_of_tables) {
              lookUp.add(new JobLookupTables(getLayerName(_tableName), "electric.job_" + _tableName, "", _job.jobid));
            }
            _job.setLookup_tables(lookUp);
          }

        }
      }
    } catch (Exception ex) {
      throw ex;
    }
    return _job;
  }

  String getLayerName(String tableName) {
    switch (tableName) {
      case "station_transformer":
        return "Station Transformer";
      case "miscnetworkfeature":
        return "Misc Network Features";
      case "fuse":
        return "Fuses";
      case "support_structure":
        return "Support Structures";
      case "primary_meter":
        return "Primary Meter";
      case "bus_bar":
        return "Bus Bar";
      case "distribution_transformer":
        return "Distribution Transformer";
      case "relay":
        return "Relay";
      case "switch":
        return "Switch";
      case "substation_boundary":
        return "Substation Boundary";
      case "ctpt":
        return "CTPT";
      case "dynamicprotectivedevice":
        return "Dynamic Protective Devices";
      case "hvtransformer":
        return "Power Transformer";
      case "substation_line":
        return "Substation Line";
      case "consumer":
        return "Consumer";
      case "electric_station":
        return "Substation Point";
      case "pf_correcting_equipment":
        return "PF Correcting Equipment";
      case "electric_line_oh_ug":
        return "Electric Lines";
      case "electric_line_oh_ug_consumer":
        return "Service Line";
      default:
        return "";
    }
  }

  public MobileJobMasterList GetTaskwiseJobsLayerData(MobileJobMasterList job) throws JsonProcessingException {
    for (JobLookupTables table : job.getLookup_tables()) {
      String query = "";
      String feeder_ss = job.getFeeder_substation_codes();
      feeder_ss = feeder_ss.replace(",", "','");
      if (job.getTask_type().equalsIgnoreCase("FEEDER")) {
        if (table.getTable_name().equalsIgnoreCase("electric.job_electric_station")) {
          query = "select row_to_json(mtbl) as shape_json from (select " + table.getShape_properties() + " from " + table.getTable_name() + " where " + table.getTable_name() + ".jobid = '" + job.getJobid() + "') as mtbl";
        } else if (table.getTable_name().equalsIgnoreCase("electric.job_distribution_transformer") ||
          table.getTable_name().equalsIgnoreCase("electric.job_support_structure") ||
          table.getTable_name().equalsIgnoreCase("electric.job_electric_line_oh_ug") ||
          table.getTable_name().equalsIgnoreCase("electric.job_consumer") ||
          table.getTable_name().equalsIgnoreCase("electric.job_electric_line_oh_ug_consumer")) {
          query = "select row_to_json(mtbl) as shape_json from (select " + table.getShape_properties() + " from " + table.getTable_name() + " where " + table.getTable_name() + ".jobid = '" + job.getJobid() + "' and " + table.getTable_name() + ".feeder_code in ('" + feeder_ss + "')) as mtbl";
        }
      } else if (job.getTask_type().equalsIgnoreCase("SUBSTATION")) {
        if (!table.getTable_name().equalsIgnoreCase("electric.job_distribution_transformer") ||
          !table.getTable_name().equalsIgnoreCase("electric.job_support_structure") ||
          !table.getTable_name().equalsIgnoreCase("electric.job_electric_line_oh_ug")) {
          query = "select row_to_json(mtbl) as shape_json from (select " + table.getShape_properties() + " from " + table.getTable_name() + " where " + table.getTable_name() + ".jobid = '" + job.getJobid() + "' and " + table.getTable_name() + ".sub_station_code in ('" + feeder_ss + "')) as mtbl";
        } else if (table.getTable_name().equalsIgnoreCase("electric.job_electric_line_oh_ug")) {
          query = "select row_to_json(mtbl) as shape_json from (select " + table.getShape_properties() + " from " + table.getTable_name() + " where is_inside_substation = true and " + table.getTable_name() + ".jobid = '" + job.getJobid() + "' and " + table.getTable_name() + ".sub_station_code in(" + feeder_ss + ")) as mtbl";
        }
      }
      if (!query.equalsIgnoreCase("")) {
        List<Map<String, Object>> _shape_json = jdbcTemplateObject.queryForList(query);
        if (_shape_json.size() > 0) {
          List<String> _shape = new ArrayList<String>();
          for (Map _tbl_row : _shape_json) {
            _shape.add(_tbl_row.get("shape_json") == null ? "" : String.valueOf(_tbl_row.get("shape_json")));
          }
          table.setShape_json(_shape);
        }
      }
    }
    return job;
  }

  public boolean IsJobDownloaded(Integer JobId) throws JsonProcessingException {
    String _job = "";
    try {
      jdbcTemplateObject.execute("update electric.job_master set is_downloaded=1 where id=" + Integer.valueOf(JobId) + "");
    } catch (Exception ex) {
      throw ex;
    }
    return true;
  }

  public List<jobattributemodel> JobAttributesMaster() {
    List<jobattributemodel> dbPreset = new ArrayList<jobattributemodel>();

    List<Map<String, Object>> layerGroupResult = jdbcTemplateObject.queryForList("SELECT feeder_type,support_structure_type_id, support_structure_type,pole_type_id, pole_type,conductor_type_id, conductor_type, conductor_size_id, conductor_size from electric.job_attribute_master");
    if (layerGroupResult.size() > 0) {
      for (Map tbl_row : layerGroupResult) {
        jobattributemodel preset = new jobattributemodel();
        preset.feeder_type = String.valueOf(tbl_row.get("feeder_type"));
        preset.support_structure_type_id = String.valueOf(tbl_row.get("support_structure_type_id"));
        preset.support_structure_type = String.valueOf(tbl_row.get("support_structure_type"));
        preset.pole_type_id = String.valueOf(tbl_row.get("pole_type_id"));
        preset.pole_type = String.valueOf(tbl_row.get("pole_type"));
        preset.conductor_type_id = String.valueOf(tbl_row.get("conductor_type_id"));
        preset.conductor_type = String.valueOf(tbl_row.get("conductor_type"));
        preset.conductor_size_id = String.valueOf(tbl_row.get("conductor_size_id"));
        preset.conductor_size = String.valueOf(tbl_row.get("conductor_size"));
        dbPreset.add(preset);
      }
    }
    return dbPreset;
  }
}
