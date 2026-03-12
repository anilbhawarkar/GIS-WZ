package com.anilscript.GetAPIwz.model;

import java.util.List;

public class CodeOfFeatures {
  public String code_of_33_kv_feeder = "";
  public String code_of_11_kv_feeder = "";
  public String code_of_lt_kv_feeder = "";
  public String code_of_33_kv_pole = "";
  public String code_of_11_kv_pole = "";
  public String code_of_lt_kv_pole = "";
  public String code_of_33_11_kv_substation = "";
  public String code_of_ehv_substation = "";
  public String code_of_dtr = "";
  public String feeder_type = "";
  public String substation_type = "";
  public String feeder_type_text = "";
  public String substation_type_text = "";
  public String name_of_33_kv_feeder = "";
  public String name_of_11_kv_feeder = "";
  public String name_of_lt_kv_feeder = "";
  public String name_of_33_11_kv_substation = "";
  public String name_of_ehv_substation = "";
  public String nature_of_job = "";
  public String erp_job_type = "";
  public String bifurcation_code_of_33_kv_feeder = "";
  public String bifurcation_code_of_ehv_substation = "";
  public String bifurcation_code_of_11_kv_feeder = "";
  public String bifurcation_code_of_33_11_kv_substation = "";
  public String bifurcation_code_of_lt_kv_feeder = "";
  public String bifurcation_name_of_33_kv_feeder = "";
  public String bifurcation_name_of_ehv_substation = "";
  public String bifurcation_name_of_11_kv_feeder = "";
  public String bifurcation_name_of_33_11_kv_substation = "";
  public String bifurcation_name_of_lt_kv_feeder = "";
  public String multiple_33_kv_feeders = "";
  public String multiple_11_kv_feeders = "";
  public String project_area;
  public String estimate_type;

  public String getWork_name() {
    return work_name;
  }

  public void setWork_name(String work_name) {
    this.work_name = work_name;
  }

  public String work_name;

  public String getOld_capacity_id() {
    return old_capacity_id;
  }

  public void setOld_capacity_id(String old_capacity_id) {
    this.old_capacity_id = old_capacity_id;
  }

  public String getNew_capacity_id() {
    return new_capacity_id;
  }

  public void setNew_capacity_id(String new_capacity_id) {
    this.new_capacity_id = new_capacity_id;
  }

  public String old_capacity_id;
  public String new_capacity_id;

  public String getDouble_circuit_feedername() {
    return double_circuit_feedername;
  }

  public void setDouble_circuit_feedername(String double_circuit_feedername) {
    this.double_circuit_feedername = double_circuit_feedername;
  }

  public String getDouble_circuit_feedercode() {
    return double_circuit_feedercode;
  }

  public void setDouble_circuit_feedercode(String double_circuit_feedercode) {
    this.double_circuit_feedercode = double_circuit_feedercode;
  }

  public String double_circuit_feedername;
  public String double_circuit_feedercode;
  public String getInterconnect_feeder() {
    return interconnect_feeder;
  }

  public void setInterconnect_feeder(String interconnect_feeder) {
    this.interconnect_feeder = interconnect_feeder;
  }

  public String interconnect_feeder;
  public List<ComplexJson> complex_list;

  public List<ComplexJson> getComplex_list() {
    return complex_list;
  }

  public void setComplex_list(List<ComplexJson> complex_list) {
    this.complex_list = complex_list;
  }

  public String getIs_bifurcation() {
    return is_bifurcation;
  }

  public void setIs_bifurcation(String is_bifurcation) {
    this.is_bifurcation = is_bifurcation;
  }

  public String getIs_bifurcation_bay() {
    return is_bifurcation_bay;
  }

  public void setIs_bifurcation_bay(String is_bifurcation_bay) {
    this.is_bifurcation_bay = is_bifurcation_bay;
  }

  public String is_bifurcation = "";
  public String is_bifurcation_bay = "";

  public String getMultiple_33_kv_feeders() {
    return multiple_33_kv_feeders;
  }

  public void setMultiple_33_kv_feeders(String multiple_33_kv_feeders) {
    this.multiple_33_kv_feeders = multiple_33_kv_feeders;
  }

  public String getMultiple_11_kv_feeders() {
    return multiple_11_kv_feeders;
  }

  public void setMultiple_11_kv_feeders(String multiple_11_kv_feeders) {
    this.multiple_11_kv_feeders = multiple_11_kv_feeders;
  }


  public String getBifurcation_name_of_33_kv_feeder() {
    return bifurcation_name_of_33_kv_feeder;
  }

  public void setBifurcation_name_of_33_kv_feeder(String bifurcation_name_of_33_kv_feeder) {
    this.bifurcation_name_of_33_kv_feeder = bifurcation_name_of_33_kv_feeder;
  }

  public String getBifurcation_name_of_ehv_substation() {
    return bifurcation_name_of_ehv_substation;
  }

  public void setBifurcation_name_of_ehv_substation(String bifurcation_name_of_ehv_substation) {
    this.bifurcation_name_of_ehv_substation = bifurcation_name_of_ehv_substation;
  }

  public String getBifurcation_name_of_11_kv_feeder() {
    return bifurcation_name_of_11_kv_feeder;
  }

  public void setBifurcation_name_of_11_kv_feeder(String bifurcation_name_of_11_kv_feeder) {
    this.bifurcation_name_of_11_kv_feeder = bifurcation_name_of_11_kv_feeder;
  }

  public String getBifurcation_name_of_33_11_kv_substation() {
    return bifurcation_name_of_33_11_kv_substation;
  }

  public void setBifurcation_name_of_33_11_kv_substation(String bifurcation_name_of_33_11_kv_substation) {
    this.bifurcation_name_of_33_11_kv_substation = bifurcation_name_of_33_11_kv_substation;
  }

  public String getBifurcation_name_of_lt_kv_feeder() {
    return bifurcation_name_of_lt_kv_feeder;
  }

  public void setBifurcation_name_of_lt_kv_feeder(String bifurcation_name_of_lt_kv_feeder) {
    this.bifurcation_name_of_lt_kv_feeder = bifurcation_name_of_lt_kv_feeder;
  }

  public String getErp_job_type() {
    return erp_job_type;
  }

  public void setErp_job_type(String erp_job_type) {
    this.erp_job_type = erp_job_type;
  }

  public String getNature_of_job() {
    return nature_of_job;
  }

  public void setNature_of_job(String nature_of_job) {
    this.nature_of_job = nature_of_job;
  }

  public String getProject_area() {
    return project_area;
  }

  public void setProject_area(String project_area) {
    this.project_area = project_area;
  }

  public String getEstimate_type() {
    return estimate_type;
  }

  public void setEstimate_type(String estimate_type) {
    this.estimate_type = estimate_type;
  }

  public String getBifurcation_code_of_33_kv_feeder() {
    return bifurcation_code_of_33_kv_feeder;
  }

  public void setBifurcation_code_of_33_kv_feeder(String bifurcation_code_of_33_kv_feeder) {
    this.bifurcation_code_of_33_kv_feeder = bifurcation_code_of_33_kv_feeder;
  }

  public String getBifurcation_code_of_ehv_substation() {
    return bifurcation_code_of_ehv_substation;
  }

  public void setBifurcation_code_of_ehv_substation(String bifurcation_code_of_ehv_substation) {
    this.bifurcation_code_of_ehv_substation = bifurcation_code_of_ehv_substation;
  }

  public String getBifurcation_code_of_11_kv_feeder() {
    return bifurcation_code_of_11_kv_feeder;
  }

  public void setBifurcation_code_of_11_kv_feeder(String bifurcation_code_of_11_kv_feeder) {
    this.bifurcation_code_of_11_kv_feeder = bifurcation_code_of_11_kv_feeder;
  }

  public String getBifurcation_code_of_33_11_kv_substation() {
    return bifurcation_code_of_33_11_kv_substation;
  }

  public void setBifurcation_code_of_33_11_kv_substation(String bifurcation_code_of_33_11_kv_substation) {
    this.bifurcation_code_of_33_11_kv_substation = bifurcation_code_of_33_11_kv_substation;
  }

  public String getBifurcation_code_of_lt_kv_feeder() {
    return bifurcation_code_of_lt_kv_feeder;
  }

  public void setBifurcation_code_of_lt_kv_feeder(String bifurcation_code_of_lt_kv_feeder) {
    this.bifurcation_code_of_lt_kv_feeder = bifurcation_code_of_lt_kv_feeder;
  }

  public String getSubstation_type_text() {
    return substation_type_text;
  }

  public void setSubstation_type_text(String substation_type_text) {
    this.substation_type_text = substation_type_text;
  }

  public String getName_of_33_kv_feeder() {
    return name_of_33_kv_feeder;
  }

  public void setName_of_33_kv_feeder(String name_of_33_kv_feeder) {
    this.name_of_33_kv_feeder = name_of_33_kv_feeder;
  }

  public String getName_of_11_kv_feeder() {
    return name_of_11_kv_feeder;
  }

  public void setName_of_11_kv_feeder(String name_of_11_kv_feeder) {
    this.name_of_11_kv_feeder = name_of_11_kv_feeder;
  }

  public String getName_of_lt_kv_feeder() {
    return name_of_lt_kv_feeder;
  }

  public void setName_of_lt_kv_feeder(String name_of_lt_kv_feeder) {
    this.name_of_lt_kv_feeder = name_of_lt_kv_feeder;
  }

  public String getName_of_33_11_kv_substation() {
    return name_of_33_11_kv_substation;
  }

  public void setName_of_33_11_kv_substation(String name_of_33_11_kv_substation) {
    this.name_of_33_11_kv_substation = name_of_33_11_kv_substation;
  }

  public String getName_of_ehv_substation() {
    return name_of_ehv_substation;
  }

  public void setName_of_ehv_substation(String name_of_ehv_substation) {
    this.name_of_ehv_substation = name_of_ehv_substation;
  }

  public String getFeeder_type_text() {
    return feeder_type_text;
  }

  public void setFeeder_type_text(String feeder_type_text) {
    this.feeder_type_text = feeder_type_text;
  }

  public String getSubstation_type() {
    return substation_type;
  }

  public void setSubstation_type(String substation_type) {
    this.substation_type = substation_type;
  }

  public String getFeeder_type() {
    return feeder_type;
  }

  public void setFeeder_type(String feeder_type) {
    this.feeder_type = feeder_type;
  }

  public String getCode_of_33_kv_feeder() {
    return code_of_33_kv_feeder;
  }

  public void setCode_of_33_kv_feeder(String code_of_33_kv_feeder) {
    this.code_of_33_kv_feeder = code_of_33_kv_feeder;
  }

  public String getCode_of_11_kv_feeder() {
    return code_of_11_kv_feeder;
  }

  public void setCode_of_11_kv_feeder(String code_of_11_kv_feeder) {
    this.code_of_11_kv_feeder = code_of_11_kv_feeder;
  }

  public String getCode_of_lt_kv_feeder() {
    return code_of_lt_kv_feeder;
  }

  public void setCode_of_lt_kv_feeder(String code_of_lt_kv_feeder) {
    this.code_of_lt_kv_feeder = code_of_lt_kv_feeder;
  }

  public String getCode_of_33_kv_pole() {
    return code_of_33_kv_pole;
  }

  public void setCode_of_33_kv_pole(String code_of_33_kv_pole) {
    this.code_of_33_kv_pole = code_of_33_kv_pole;
  }

  public String getCode_of_11_kv_pole() {
    return code_of_11_kv_pole;
  }

  public void setCode_of_11_kv_pole(String code_of_11_kv_pole) {
    this.code_of_11_kv_pole = code_of_11_kv_pole;
  }

  public String getCode_of_lt_kv_pole() {
    return code_of_lt_kv_pole;
  }

  public void setCode_of_lt_kv_pole(String code_of_lt_kv_pole) {
    this.code_of_lt_kv_pole = code_of_lt_kv_pole;
  }

  public String getCode_of_33_11_kv_substation() {
    return code_of_33_11_kv_substation;
  }

  public void setCode_of_33_11_kv_substation(String code_of_33_11_kv_substation) {
    this.code_of_33_11_kv_substation = code_of_33_11_kv_substation;
  }

  public String getCode_of_ehv_substation() {
    return code_of_ehv_substation;
  }

  public void setCode_of_ehv_substation(String code_of_ehv_substation) {
    this.code_of_ehv_substation = code_of_ehv_substation;
  }

  public String getCode_of_dtr() {
    return code_of_dtr;
  }

  public void setCode_of_dtr(String code_of_dtr) {
    this.code_of_dtr = code_of_dtr;
  }
}
