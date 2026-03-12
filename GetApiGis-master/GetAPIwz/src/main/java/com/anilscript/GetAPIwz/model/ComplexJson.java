package com.anilscript.GetAPIwz.model;

public class ComplexJson {
  public Integer type = 0;
  public String code = "";
  public String name = "";
  public String ss_code = "";
  public String ss_name = "";
  public String ss_type = "";

  public String getSs_type() {
    return ss_type;
  }

  public void setSs_type(String ss_type) {
    this.ss_type = ss_type;
  }

  public String getSs_name() {
    return ss_name;
  }

  public void setSs_name(String ss_name) {
    this.ss_name = ss_name;
  }

  public Integer getType() {
    return type;
  }

  public void setType(Integer type) {
    this.type = type;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getSs_code() {
    return ss_code;
  }

  public void setSs_code(String ss_code) {
    this.ss_code = ss_code;
  }

  public String getCode() {
    return code;
  }

  public void setCode(String code) {
    this.code = code;
  }
}
