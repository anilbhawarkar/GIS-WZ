package com.anilscript.GetAPIwz.model;

public class RapdrpDeletedDataModel {
  public String objectid;
  public String feeder_code;
  public String feeder_type; //11KV,33KV,LT,PROP11KV,PROP33KV,PROPLT

  public String getObjectid() {
    return objectid;
  }

  public void setObjectid(String objectid) {
    this.objectid = objectid;
  }

  public String getFeeder_code() {
    return feeder_code;
  }

  public void setFeeder_code(String feeder_code) {
    this.feeder_code = feeder_code;
  }

  public String getFeeder_type() {
    return feeder_type;
  }

  public void setFeeder_type(String feeder_type) {
    this.feeder_type = feeder_type;
  }
}
