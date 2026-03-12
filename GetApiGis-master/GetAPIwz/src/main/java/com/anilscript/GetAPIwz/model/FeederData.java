package com.anilscript.GetAPIwz.model;

import java.util.List;

public class FeederData {
  public List<RapdrpConsumer> consumer_data;
  public List<RapdrpSwitch> switch_data;
  public List<RapdrpDTR_11_04_kv> dtr_11_04_kv_data;
  public List<RapdrpHTElectricLine> ht_electric_line_data;
  public List<RapdrpMeter> meter_data;
  public List<RapdrpPole_11_kv> pole_11_kv_data;
  public List<RapdrpSubstation_33_11_kv> substation_33_11_kv_data;
  public List<RapdrpDeletedDataModel> deleted_data;
  public boolean feeder_survey_completed;
  public String username;
  public String feeder_code;

  public List<RapdrpConsumer> getConsumer_data() {
    return consumer_data;
  }

  public void setConsumer_data(List<RapdrpConsumer> consumer_data) {
    this.consumer_data = consumer_data;
  }

  public boolean isFeeder_survey_completed() {
    return feeder_survey_completed;
  }

  public void setFeeder_survey_completed(boolean feeder_survey_completed) {
    this.feeder_survey_completed = feeder_survey_completed;
  }

  public String getUsername() {
    return username;
  }

  public void setUsername(String username) {
    this.username = username;
  }

  public String getFeeder_code() {
    return feeder_code;
  }

  public void setFeeder_code(String feeder_code) {
    this.feeder_code = feeder_code;
  }

  public List<RapdrpSwitch> getSwitch_data() {
    return switch_data;
  }
  public void setSwitch_data(List<RapdrpSwitch> switch_data) {
    this.switch_data = switch_data;
  }

  public List<RapdrpDTR_11_04_kv> getDtr_11_04_kv_data() {
    return dtr_11_04_kv_data;
  }

  public void setDtr_11_04_kv_data(List<RapdrpDTR_11_04_kv> dtr_11_04_kv_data) {
    this.dtr_11_04_kv_data = dtr_11_04_kv_data;
  }

  public List<RapdrpHTElectricLine> getHt_electric_line_data() {
    return ht_electric_line_data;
  }

  public void setHt_electric_line_data(List<RapdrpHTElectricLine> ht_electric_line_data) {
    this.ht_electric_line_data = ht_electric_line_data;
  }

  public List<RapdrpMeter> getMeter_data() {
    return meter_data;
  }

  public void setMeter_data(List<RapdrpMeter> meter_data) {
    this.meter_data = meter_data;
  }

  public List<RapdrpPole_11_kv> getPole_11_kv_data() {
    return pole_11_kv_data;
  }

  public void setPole_11_kv_data(List<RapdrpPole_11_kv> pole_11_kv_data) {
    this.pole_11_kv_data = pole_11_kv_data;
  }

  public List<RapdrpSubstation_33_11_kv> getSubstation_33_11_kv_data() {
    return substation_33_11_kv_data;
  }
  public void setSubstation_33_11_kv_data(List<RapdrpSubstation_33_11_kv> substation_33_11_kv_data) {
    this.substation_33_11_kv_data = substation_33_11_kv_data;
  }

  public List<RapdrpDeletedDataModel> getDeleted_data() {
    return deleted_data;
  }
  public void setDeleted_data(List<RapdrpDeletedDataModel> deleted_data) {
    this.deleted_data = deleted_data;
  }
}
