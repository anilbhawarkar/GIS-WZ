package com.anilscript.GetAPIwz.model;

import java.util.ArrayList;
import java.util.List;

public class MobileJobMasterList {
  public String jobid = "";
  public String name = "";
  public String description = "";
  public String task_instructions = "";
  public String created_datetime = "";
  public String created_by = "";
  public String modified_datetime = "";
  public String modified_by = "";
  public String circlecode = "";
  public String divisioncode = "";
  public String dccode = "";
  public String startdate = "";
  public String enddate = "";
  public String jobstatus = "";
  public String jobtype = "";
  public String jobtype_name = "";
  public String job_number = "";
  public String nature_of_job = "";
  public String groupid = "";
  public String job_type_name = "";
  public Integer scheme_type = 0;
  public String is_bifurcation_job = "false";
  public CodeOfFeatures code_of_features;
  public List<JobLookupTables> lookup_tables;
  public String task_type = "";
  public String feeder_substation_codes = "";
  public String last_pole_code = "";
  public String last_pole_child = "";

  public String getGroupid() {
    return groupid;
  }

  public void setGroupid(String groupid) {
    this.groupid = groupid;
  }

  public String getIs_bifurcation_job() {
    return is_bifurcation_job;
  }

  public void setIs_bifurcation_job(String is_bifurcation_job) {
    this.is_bifurcation_job = is_bifurcation_job;
  }

  public MobileJobMasterList() {
    this.lookup_tables = new ArrayList<JobLookupTables>();
  }

  public String getTask_type() {
    return task_type;
  }

  public void setTask_type(String task_type) {
    this.task_type = task_type;
  }

  public String getFeeder_substation_codes() {
    return feeder_substation_codes;
  }

  public void setFeeder_substation_codes(String feeder_substation_codes) {
    this.feeder_substation_codes = feeder_substation_codes;
  }

  public String getNature_of_job() {
    return nature_of_job;
  }

  public void setNature_of_job(String nature_of_job) {
    this.nature_of_job = nature_of_job;
  }

  public String getJobid() {
    return jobid;
  }

  public void setJobid(String jobid) {
    this.jobid = jobid;
  }

  public String getName() {
    return name;
  }

  public void setName(String name) {
    this.name = name;
  }

  public String getDescription() {
    return description;
  }

  public void setDescription(String description) {
    this.description = description;
  }

  public String getTask_instructions() {
    return task_instructions;
  }

  public void setTask_instructions(String task_instructions) {
    this.task_instructions = task_instructions;
  }

  public String getCreated_datetime() {
    return created_datetime;
  }

  public void setCreated_datetime(String created_datetime) {
    this.created_datetime = created_datetime;
  }

  public String getCreated_by() {
    return created_by;
  }

  public void setCreated_by(String created_by) {
    this.created_by = created_by;
  }

  public String getModified_datetime() {
    return modified_datetime;
  }

  public void setModified_datetime(String modified_datetime) {
    this.modified_datetime = modified_datetime;
  }

  public String getModified_by() {
    return modified_by;
  }

  public void setModified_by(String modified_by) {
    this.modified_by = modified_by;
  }

  public String getCirclecode() {
    return circlecode;
  }

  public void setCirclecode(String circlecode) {
    this.circlecode = circlecode;
  }

  public String getDivisioncode() {
    return divisioncode;
  }

  public void setDivisioncode(String divisioncode) {
    this.divisioncode = divisioncode;
  }

  public String getDccode() {
    return dccode;
  }

  public void setDccode(String dccode) {
    this.dccode = dccode;
  }

  public String getStartdate() {
    return startdate;
  }

  public void setStartdate(String startdate) {
    this.startdate = startdate;
  }

  public String getEnddate() {
    return enddate;
  }

  public void setEnddate(String enddate) {
    this.enddate = enddate;
  }

  public String getJobstatus() {
    return jobstatus;
  }

  public void setJobstatus(String jobstatus) {
    this.jobstatus = jobstatus;
  }

  public String getJobtype() {
    return jobtype;
  }

  public void setJobtype(String jobtype) {
    this.jobtype = jobtype;
  }

  public String getJobtype_name() {
    return jobtype_name;
  }

  public void setJobtype_name(String jobtype_name) {
    this.jobtype_name = jobtype_name;
  }

  public String getJob_number() {
    return job_number;
  }

  public void setJob_number(String job_number) {
    this.job_number = job_number;
  }

  public CodeOfFeatures getCode_of_features() {
    return code_of_features;
  }

  public void setCode_of_features(CodeOfFeatures code_of_features) {
    this.code_of_features = code_of_features;
  }

  public List<JobLookupTables> getLookup_tables() {
    return lookup_tables;
  }

  public void setLookup_tables(List<JobLookupTables> lookup_tables) {
    this.lookup_tables = lookup_tables;
  }

  public Integer getScheme_type() {
    return scheme_type;
  }

  public void setScheme_type(Integer scheme_type) {
    this.scheme_type = scheme_type;
  }
}
