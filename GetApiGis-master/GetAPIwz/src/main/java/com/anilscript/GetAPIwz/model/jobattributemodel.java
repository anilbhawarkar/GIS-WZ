package com.anilscript.GetAPIwz.model;

import lombok.Data;

@Data
public class jobattributemodel {
  public String feeder_type;
  public String support_structure_type_id;
  public String support_structure_type;
  public String pole_type_id;
  public String pole_type;
  public String conductor_type_id;
  public String conductor_type;
  public String conductor_size_id;
  public String conductor_size;


  public String getFeeder_type() {
    return feeder_type;
  }

  public void setFeeder_type(String feeder_type) {
    this.feeder_type = feeder_type;
  }

  public String getSupport_structure_type_id() {
    return support_structure_type_id;
  }

  public void setSupport_structure_type_id(String support_structure_type_id) {
    this.support_structure_type_id = support_structure_type_id;
  }

  public String getSupport_structure_type() {
    return support_structure_type;
  }

  public void setSupport_structure_type(String support_structure_type) {
    this.support_structure_type = support_structure_type;
  }

  public String getPole_type_id() {
    return pole_type_id;
  }

  public void setPole_type_id(String pole_type_id) {
    this.pole_type_id = pole_type_id;
  }

  public String getPole_type() {
    return pole_type;
  }

  public void setPole_type(String pole_type) {
    this.pole_type = pole_type;
  }

  public String getConductor_type_id() {
    return conductor_type_id;
  }

  public void setConductor_type_id(String conductor_type_id) {
    this.conductor_type_id = conductor_type_id;
  }

  public String getConductor_type() {
    return conductor_type;
  }

  public void setConductor_type(String conductor_type) {
    this.conductor_type = conductor_type;
  }

  public String getConductor_size_id() {
    return conductor_size_id;
  }

  public void setConductor_size_id(String conductor_size_id) {
    this.conductor_size_id = conductor_size_id;
  }

  public String getConductor_size() {
    return conductor_size;
  }

  public void setConductor_size(String conductor_size) {
    this.conductor_size = conductor_size;
  }
}
