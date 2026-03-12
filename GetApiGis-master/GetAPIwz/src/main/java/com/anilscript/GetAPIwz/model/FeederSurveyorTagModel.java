package com.anilscript.GetAPIwz.model;

import lombok.Data;

@Data
public class FeederSurveyorTagModel {
    public Integer feederuserid;
    public String assigned_by;
    public String assigned_on;
    public String feeder_33_kv_code;
    public String feeder_11_kv_code;
    public String lt_feeder_code;
    public String user_id;
    public Integer is_active;
    public String code_of_distribution_center;

    public Integer approval_flag;
    public String feeder_code;
    public String feeder_survey_type;

    public String getFeeder_survey_type() {
        return feeder_survey_type;
    }

    public void setFeeder_survey_type(String feeder_survey_type) {
        this.feeder_survey_type = feeder_survey_type;
    }

    public Integer getFeederuserid() {
        return feederuserid;
    }

    public void setFeederuserid(Integer feederuserid) {
        this.feederuserid = feederuserid;
    }

    public String getAssigned_by() {
        return assigned_by;
    }

    public void setAssigned_by(String assigned_by) {
        this.assigned_by = assigned_by;
    }

    public String getAssigned_on() {
        return assigned_on;
    }

    public void setAssigned_on(String assigned_on) {
        this.assigned_on = assigned_on;
    }

    public String getFeeder_33_kv_code() {
        return feeder_33_kv_code;
    }

    public void setFeeder_33_kv_code(String feeder_33_kv_code) {
        this.feeder_33_kv_code = feeder_33_kv_code;
    }

    public String getFeeder_11_kv_code() {
        return feeder_11_kv_code;
    }

    public void setFeeder_11_kv_code(String feeder_11_kv_code) {
        this.feeder_11_kv_code = feeder_11_kv_code;
    }

    public String getLt_feeder_code() {
        return lt_feeder_code;
    }

    public void setLt_feeder_code(String lt_feeder_code) {
        this.lt_feeder_code = lt_feeder_code;
    }

    public String getUser_id() {
        return user_id;
    }

    public void setUser_id(String user_id) {
        this.user_id = user_id;
    }

    public Integer getIs_active() {
        return is_active;
    }

    public void setIs_active(Integer is_active) {
        this.is_active = is_active;
    }

    public String getCode_of_distribution_center() {
        return code_of_distribution_center;
    }

    public void setCode_of_distribution_center(String code_of_distribution_center) {
        this.code_of_distribution_center = code_of_distribution_center;
    }

    public Integer getApproval_flag() {
        return approval_flag;
    }

    public void setApproval_flag(Integer approval_flag) {
        this.approval_flag = approval_flag;
    }

    public String getFeeder_code() {
        return feeder_code;
    }

    public void setFeeder_code(String feeder_code) {
        this.feeder_code = feeder_code;
    }
}
