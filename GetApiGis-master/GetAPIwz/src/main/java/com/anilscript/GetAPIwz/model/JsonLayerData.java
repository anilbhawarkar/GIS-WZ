package com.anilscript.GetAPIwz.model;

import java.util.List;

public class JsonLayerData {
  public String jobid;
  public String is_bifurcation_job = "false";
  public List<layerData> layer_data;
  public boolean is_completed;
  public List<deletedShapes> deleted_shapes;
  public List<DTRFeeder> dtr_feeder_code;
  public String feeder_substation_codes;
  public String task_type;
  public String groupid;

  public String getLast_pole_code() {
    return last_pole_code;
  }

  public void setLast_pole_code(String last_pole_code) {
    this.last_pole_code = last_pole_code;
  }

  public String getLast_pole_child() {
    return last_pole_child;
  }

  public void setLast_pole_child(String last_pole_child) {
    this.last_pole_child = last_pole_child;
  }

  public String last_pole_code;
  public String last_pole_child;

  public String getAssign_end_date() {
    return assign_end_date;
  }

  public void setAssign_end_date(String assign_end_date) {
    this.assign_end_date = assign_end_date;
  }

  public String assign_end_date;

  public String getGroupid() {
    return groupid;
  }

  public void setGroupid(String groupid) {
    this.groupid = groupid;
  }

  public List<DTRFeeder> getDtr_feeder_code() {
    return dtr_feeder_code;
  }

  public void setDtr_feeder_code(List<DTRFeeder> dtr_feeder_code) {
    this.dtr_feeder_code = dtr_feeder_code;
  }

  public String getFeeder_substation_codes() {
    return feeder_substation_codes;
  }

  public String getTask_type() {
    return task_type;
  }

  public void setTask_type(String task_type) {
    this.task_type = task_type;
  }

  public String getIs_bifurcation_job() {
    return is_bifurcation_job;
  }

  public void setIs_bifurcation_job(String is_bifurcation_job) {
    this.is_bifurcation_job = is_bifurcation_job;
  }

  public void setFeeder_substation_codes(String feeder_substation_codes) {
    this.feeder_substation_codes = feeder_substation_codes;
  }

  public String getJobid() {
    return jobid;
  }

  public void setJobid(String jobid) {
    this.jobid = jobid;
  }

  public List<layerData> getLayer_data() {
    return layer_data;
  }

  public void setLayer_data(List<layerData> layer_data) {
    this.layer_data = layer_data;
  }

  public boolean isIs_completed() {
    return is_completed;
  }

  public void setIs_completed(boolean is_completed) {
    this.is_completed = is_completed;
  }

  public List<deletedShapes> getDeleted_shapes() {
    return deleted_shapes;
  }

  public void setDeleted_shapes(List<deletedShapes> deleted_shapes) {
    this.deleted_shapes = deleted_shapes;
  }
}
