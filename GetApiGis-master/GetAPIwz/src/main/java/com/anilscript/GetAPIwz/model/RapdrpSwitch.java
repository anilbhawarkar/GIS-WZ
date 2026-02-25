package com.anilscript.GetAPIwz.model;

public class RapdrpSwitch {
  public Integer ogc_fid;
  public String objectid;
  public String feeder_code;
  public String pole_code;
  public String sub_station_code;
  public String wkb_geometry;
  public String created_by;
  public String created_date;
  public String modified_by;
  public String modified_date;
  public boolean is_modified;
  public String feeder_type ; //11KV,33KV,LT,PROP11KV,PROP33KV,PROPLT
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

  public String getPole_code() {
    return pole_code;
  }

  public void setPole_code(String pole_code) {
    this.pole_code = pole_code;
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

  public String getCreated_date() {
    return created_date;
  }

  public void setCreated_date(String created_date) {
    this.created_date = created_date;
  }

  public String getModified_by() {
    return modified_by;
  }

  public void setModified_by(String modified_by) {
    this.modified_by = modified_by;
  }

  public String getModified_date() {
    return modified_date;
  }

  public void setModified_date(String modified_date) {
    this.modified_date = modified_date;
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
}
