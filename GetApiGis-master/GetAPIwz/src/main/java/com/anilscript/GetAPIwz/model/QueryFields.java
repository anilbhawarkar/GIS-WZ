package com.anilscript.GetAPIwz.model;

public class QueryFields {
  public int layer_id;
  public int field_sequence;
  public String field_name;
  public String field_display_name;
  public String field_type;
  public String data_type;
  public String master_table_name;

  public int getLayer_id() {
    return layer_id;
  }

  public void setLayer_id(int layer_id) {
    this.layer_id = layer_id;
  }

  public int getField_sequence() {
    return field_sequence;
  }

  public void setField_sequence(int field_sequence) {
    this.field_sequence = field_sequence;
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

  public String getMaster_table_name() {
    return master_table_name;
  }

  public void setMaster_table_name(String master_table_name) {
    this.master_table_name = master_table_name;
  }
}
