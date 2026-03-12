package com.anilscript.GetAPIwz.model;

import lombok.Data;

@Data
public class FeederSurveyorHistoryModel {
    public String code_of_feeder;
    public String code_of_distribution_center;
    public String activity;
    public String activity_by;
    public String activity_on;
    public String tagged_user;
    public Integer activity_flag;
    public String getCode_of_feeder() {
        return code_of_feeder;
    }

    public void setCode_of_feeder(String code_of_feeder) {
        this.code_of_feeder = code_of_feeder;
    }

    public String getCode_of_distribution_center() {
        return code_of_distribution_center;
    }

    public void setCode_of_distribution_center(String code_of_distribution_center) {
        this.code_of_distribution_center = code_of_distribution_center;
    }

    public String getActivity() {
        return activity;
    }

    public void setActivity(String activity) {
        this.activity = activity;
    }

    public String getActivity_by() {
        return activity_by;
    }

    public void setActivity_by(String activity_by) {
        this.activity_by = activity_by;
    }

    public String getActivity_on() {
        return activity_on;
    }

    public void setActivity_on(String activity_on) {
        this.activity_on = activity_on;
    }

    public String getTagged_user() {
        return tagged_user;
    }

    public void setTagged_user(String tagged_user) {
        this.tagged_user = tagged_user;
    }

    public Integer getActivity_flag() {
        return activity_flag;
    }

    public void setActivity_flag(Integer activity_flag) {
        this.activity_flag = activity_flag;
    }
}
