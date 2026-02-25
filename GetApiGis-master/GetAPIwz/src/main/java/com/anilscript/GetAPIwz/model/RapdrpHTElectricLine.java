package com.anilscript.GetAPIwz.model;

public class RapdrpHTElectricLine {
  public Integer ogc_fid;
  public String objectid;
  public String from_shape_code;
  public String to_shape_code;
  public String feeder_code;
  public String sub_station_code;
  public String wkb_geometry;
  public Integer conductor_type;
  public Integer conductor_size;
  public String created_by;
  public String created_datetime;
  public String modified_by;
  public String modified_datetime;
  public boolean is_modified;
  public String feeder_type ; //11KV,33KV,LT,PROP11KV,PROP33KV,PROPLT
  public String survey_type ; //PROPOSED,EXISTING
  public Integer is_deleted;
  public Integer scheme_type ;

  public Integer getScheme_type() {
    return scheme_type;
  }

  public void setScheme_type(Integer scheme_type) {
    this.scheme_type = scheme_type;
  }

  public String getSurvey_type() {
    return survey_type;
  }

  public void setSurvey_type(String survey_type) {
    this.survey_type = survey_type;
  }

  public Integer getConductor_type() {
    return conductor_type;
  }

  public void setConductor_type(Integer conductor_type) {
    this.conductor_type = conductor_type;
  }

  public Integer getConductor_size() {
    return conductor_size;
  }

  public void setConductor_size(Integer conductor_size) {
    this.conductor_size = conductor_size;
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

  public String getFrom_shape_code() {
    return from_shape_code;
  }

  public void setFrom_shape_code(String from_shape_code) {
    this.from_shape_code = from_shape_code;
  }

  public String getTo_shape_code() {
    return to_shape_code;
  }

  public void setTo_shape_code(String to_shape_code) {
    this.to_shape_code = to_shape_code;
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
  public Integer getIs_deleted() {
    return is_deleted;
  }

  public void setIs_deleted(Integer is_deleted) {
    this.is_deleted = is_deleted;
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
