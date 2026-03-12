package com.anilscript.GetAPIwz.model;

import java.util.List;

public class JobLookupTables {
  public String layer_name;
  public String table_name;
  public String feeder_ss_type;
  public String job_id;
  public List<String> shape_json;
  public String shape_properties;

  public JobLookupTables() {

  }
  public JobLookupTables(String layer_name, String table_name, String feeder_ss_type, String job_id) {
    this.layer_name = layer_name;
    this.table_name = table_name;
    this.feeder_ss_type = feeder_ss_type;
    this.job_id = job_id;
  }

  public String getShape_properties() {
    return shape_properties;
  }

  public void setShape_properties(String shape_properties) {
    this.shape_properties = shape_properties;
  }

  public List<String> getShape_json() {
    return shape_json;
  }

  public void setShape_json(List<String> shape_json) {
    this.shape_json = shape_json;
  }

  public String getLayer_name() {
    return layer_name;
  }

  public void setLayer_name(String layer_name) {
    this.layer_name = layer_name;
  }

  public String getTable_name() {
    return table_name;
  }

  public void setTable_name(String table_name) {
    this.table_name = table_name;
  }

  public String getFeeder_ss_type() {
    return feeder_ss_type;
  }

  public void setFeeder_ss_type(String feeder_ss_type) {
    this.feeder_ss_type = feeder_ss_type;
  }

  public String getJob_id() {
    return job_id;
  }

  public void setJob_id(String job_id) {
    this.job_id = job_id;
  }
}
