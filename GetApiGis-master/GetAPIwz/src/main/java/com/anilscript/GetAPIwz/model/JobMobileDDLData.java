package com.anilscript.GetAPIwz.model;

public class JobMobileDDLData {
  public String id;
  public String name;
  public String virtualtablename;
  public boolean is_disable = false;

  public boolean isIs_disable() {
    return is_disable;
  }

  public void setIs_disable(boolean is_disable) {
    this.is_disable = is_disable;
  }

  public String getVirtualtablename() {
    return virtualtablename;
  }

  public void setVirtualtablename(String virtualtablename) {
    this.virtualtablename = virtualtablename;
  }

  public JobMobileDDLData() {
  }

  public JobMobileDDLData(String id, String name) {
    this.id = id;
    this.name = name;
  }

  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }
}
