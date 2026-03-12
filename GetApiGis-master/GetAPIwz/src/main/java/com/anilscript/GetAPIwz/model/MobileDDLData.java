package com.anilscript.GetAPIwz.model;

import lombok.Data;

@Data
public class MobileDDLData {
  public Integer id;
  public String name;
  public String virtualtablename;

  public String getVirtualtablename() {
    return virtualtablename;
  }

  public void setVirtualtablename(String virtualtablename) {
    this.virtualtablename = virtualtablename;
  }

  public MobileDDLData() {
  }

  public MobileDDLData(Integer id, String name) {
    this.id = id;
    this.name = name;
  }

  public Integer getId() {
    return id;
  }

  public void setId(Integer id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }
}
