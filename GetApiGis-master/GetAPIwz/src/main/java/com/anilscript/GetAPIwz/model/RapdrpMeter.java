package com.anilscript.GetAPIwz.model;

public class RapdrpMeter {
  public Integer ogc_fid;
  public String objectid;
  public String feeder_code;
  public String sub_station_code;
  public String wkb_geometry;
  public String created_by;
  public String created_datetime;
  public String modified_by;
  public String modified_datetime;
  public Integer meter_make;
  public Integer meter_capacity;
  public String meter_serial_number;
  public String pole_code;
  public String dtr_code;
  public boolean is_modified;
  public String feeder_type; //11KV,33KV,LT,PROP11KV,PROP33KV,PROPLT
  public String survey_type; //PROPOSED,EXISTING

  public String getSurvey_type() {
    return survey_type;
  }

  public void setSurvey_type(String survey_type) {
    this.survey_type = survey_type;
  }

  public boolean isIs_modified() {
    return is_modified;
  }

  public void setIs_modified(boolean is_modified) {
    this.is_modified = is_modified;
  }

  public Integer getOgc_fid() {
    return ogc_fid;
  }

  public void setOgc_fid(Integer ogc_fid) {
    this.ogc_fid = ogc_fid;
  }

  public String getFeeder_code() {
    return feeder_code;
  }

  public void setFeeder_code(String feeder_code) {
    this.feeder_code = feeder_code;
  }

  public String getSub_station_code() {
    return sub_station_code;
  }

  public void setSub_station_code(String sub_station_code) {
    this.sub_station_code = sub_station_code;
  }

  public String getWkb_geometry() {
    return wkb_geometry;
  }

  public void setWkb_geometry(String wkb_geometry) {
    this.wkb_geometry = wkb_geometry;
  }

  public String getCreated_by() {
    return created_by;
  }

  public void setCreated_by(String created_by) {
    this.created_by = created_by;
  }

  public String getModified_by() {
    return modified_by;
  }

  public void setModified_by(String modified_by) {
    this.modified_by = modified_by;
  }

  public Integer getMeter_make() {
    return meter_make;
  }

  public void setMeter_make(Integer meter_make) {
    this.meter_make = meter_make;
  }

  public Integer getMeter_capacity() {
    return meter_capacity;
  }

  public void setMeter_capacity(Integer meter_capacity) {
    this.meter_capacity = meter_capacity;
  }

  public String getMeter_serial_number() {
    return meter_serial_number;
  }

  public void setMeter_serial_number(String meter_serial_number) {
    this.meter_serial_number = meter_serial_number;
  }

  public String getPole_code() {
    return pole_code;
  }

  public void setPole_code(String pole_code) {
    this.pole_code = pole_code;
  }

  public String getDtr_code() {
    return dtr_code;
  }

  public void setDtr_code(String dtr_code) {
    this.dtr_code = dtr_code;
  }

  public String getObjectid() {
    return objectid;
  }

  public void setObjectid(String objectid) {
    this.objectid = objectid;
  }

  public String getFeeder_type() {
    return feeder_type;
  }

  public void setFeeder_type(String feeder_type) {
    this.feeder_type = feeder_type;
  }

  public String getCreated_datetime() {
    return created_datetime;
  }

  public void setCreated_datetime(String created_datetime) {
    this.created_datetime = created_datetime;
  }

  public String getModified_datetime() {
    return modified_datetime;
  }

  public void setModified_datetime(String modified_datetime) {
    this.modified_datetime = modified_datetime;
  }
}
