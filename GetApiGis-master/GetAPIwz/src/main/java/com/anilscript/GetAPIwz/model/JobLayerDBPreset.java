package com.anilscript.GetAPIwz.model;

import java.util.List;

public class JobLayerDBPreset {
  public Integer layer_id;
  public String field_name;
  public String field_display_name;
  public String field_type;
  public String data_type;
  public boolean is_mandatory;
  public boolean is_visible;

  public boolean isIs_mobile_visible() {
    return is_mobile_visible;
  }

  public void setIs_mobile_visible(boolean is_mobile_visible) {
    this.is_mobile_visible = is_mobile_visible;
  }

  public boolean is_mobile_visible;
  public String master_table_name;
  public String ddl_master_table_name;
  public boolean is_internal;
  public String assigned_value;
  public String temp_assigned_value;
  public String virtualtablename;
  public List<JobMobileDDLData> ddlMasterValues;
  public JobLayerDBPreset() {
  }

  public String getMaster_table_name() {
    return master_table_name;
  }

  public void setMaster_table_name(String master_table_name) {
    this.master_table_name = master_table_name;
  }

  public String getVirtualtablename() {
    return virtualtablename;
  }

  public void setVirtualtablename(String virtualtablename) {
    this.virtualtablename = virtualtablename;
  }

  public JobLayerDBPreset(Integer layer_id, String field_name, String field_display_name, String field_type, String data_type, boolean is_mandatory, boolean is_visible, String ddl_master_table_name, boolean is_internal, List<JobMobileDDLData> ddlMasterValues) {
    this.layer_id = layer_id;
    this.field_name = field_name;
    this.field_display_name = field_display_name;
    this.field_type = field_type;
    this.data_type = data_type;
    this.is_mandatory = is_mandatory;
    this.is_visible = is_visible;
    this.ddl_master_table_name = ddl_master_table_name;
    this.is_internal = is_internal;
    this.ddlMasterValues = ddlMasterValues;
  }

  public Integer getLayer_id() {
    return layer_id;
  }

  public void setLayer_id(Integer layer_id) {
    this.layer_id = layer_id;
  }

  public String getField_name() {
    return field_name;
  }

  public void setField_name(String field_name) {
    this.field_name = field_name;
  }

  public String getField_display_name() {
    return field_display_name;
  }

  public void setField_display_name(String field_display_name) {
    this.field_display_name = field_display_name;
  }

  public String getField_type() {
    return field_type;
  }

  public void setField_type(String field_type) {
    this.field_type = field_type;
  }

  public String getData_type() {
    return data_type;
  }

  public void setData_type(String data_type) {
    this.data_type = data_type;
  }

  public boolean isIs_mandatory() {
    return is_mandatory;
  }

  public void setIs_mandatory(boolean is_mandatory) {
    this.is_mandatory = is_mandatory;
  }

  public boolean isIs_visible() {
    return is_visible;
  }

  public void setIs_visible(boolean is_visible) {
    this.is_visible = is_visible;
  }

  public String getDdl_master_table_name() {
    return ddl_master_table_name;
  }

  public void setDdl_master_table_name(String ddl_master_table_name) {
    this.ddl_master_table_name = ddl_master_table_name;
  }

  public boolean isIs_internal() {
    return is_internal;
  }

  public void setIs_internal(boolean is_internal) {
    this.is_internal = is_internal;
  }

  public List<JobMobileDDLData> getDdlMasterValues() {
    return ddlMasterValues;
  }

  public void setDdlMasterValues(List<JobMobileDDLData> ddlMasterValues) {
    this.ddlMasterValues = ddlMasterValues;
  }

  public String getAssigned_value() {
    return assigned_value;
  }

  public void setAssigned_value(String assigned_value) {
    this.assigned_value = assigned_value;
  }

  public String getTemp_assigned_value() {
    return temp_assigned_value;
  }
  public void setTemp_assigned_value(String temp_assigned_value) {
    this.temp_assigned_value = temp_assigned_value;
  }
}
