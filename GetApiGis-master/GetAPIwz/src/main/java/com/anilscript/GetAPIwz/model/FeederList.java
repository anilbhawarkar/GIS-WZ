package com.anilscript.GetAPIwz.model;

import lombok.Data;

@Data
public class FeederList {
    public String code_of_region;
    public String code_of_circle;
    public String code_of_division;
    public String name_of_distribution_center;
    public String code_of_distribution_center;
    public String code_of_33_kv_feeder;
    public String name_of_33_kv_feeder;
    public String name_of_33_11_kv_substation_11kv;
    public String code_of_33_11_kv_substation_11kv;
    public String name_of_33_11_kv_substation_33kv;
    public String code_of_33_11_kv_substation_33kv;
    public String category_of_11_kv_feeder;
    public String code_of_11_kv_feeder;
    public String name_of_11_kv_feeder;
    public String search_33KV_feeder;
    public String search_11KV_feeder;
    public Integer search_type;

    public String feeder_33_kv_user;
    public String feeder_33_kv_assigned_on;

    public String feeder_11_kv_user;
    public String feeder_11_kv_assigned_on;

    public String  user_name_33_kv;
    public String user_name_11_kv;

    public Integer feederuserid_33_kv;
    public Integer feederuserid_11_kv;

    public String  completion_request;
    public String completion_request_date;

    public Integer is_completed;
    public Integer page_no;
    public Integer page_size;
    public Long row_no;
    public Long total_rows;

    public String name_of_ehv_substation;
    public String code_of_ehv_substation;
    public String feeder_survey_type;
    public Integer id;


    public String name_of_region;
    public String name_of_circle;
    public String name_of_division;

    public String getName_of_region() {
        return name_of_region;
    }

    public void setName_of_region(String name_of_region) {
        this.name_of_region = name_of_region;
    }

    public String getName_of_circle() {
        return name_of_circle;
    }

    public void setName_of_circle(String name_of_circle) {
        this.name_of_circle = name_of_circle;
    }

    public String getName_of_division() {
        return name_of_division;
    }

    public void setName_of_division(String name_of_division) {
        this.name_of_division = name_of_division;
    }

    public String getName_of_33_11_kv_substation_11kv() {
        return name_of_33_11_kv_substation_11kv;
    }

    public void setName_of_33_11_kv_substation_11kv(String name_of_33_11_kv_substation_11kv) {
        this.name_of_33_11_kv_substation_11kv = name_of_33_11_kv_substation_11kv;
    }
    public String getCode_of_33_11_kv_substation_11kv() {
        return code_of_33_11_kv_substation_11kv;
    }

    public void setCode_of_33_11_kv_substation_11kv(String code_of_33_11_kv_substation_11kv) {
        this.code_of_33_11_kv_substation_11kv = code_of_33_11_kv_substation_11kv;
    }

    public String getName_of_33_11_kv_substation_33kv() {
        return name_of_33_11_kv_substation_33kv;
    }

    public void setName_of_33_11_kv_substation_33kv(String name_of_33_11_kv_substation_33kv) {
        this.name_of_33_11_kv_substation_33kv = name_of_33_11_kv_substation_33kv;
    }
    public String getCode_of_33_11_kv_substation_33kv() {
        return code_of_33_11_kv_substation_33kv;
    }

    public void setCode_of_33_11_kv_substation_33kv(String code_of_33_11_kv_substation_33kv) {
        this.code_of_33_11_kv_substation_33kv = code_of_33_11_kv_substation_33kv;
    }

    public String getName_of_ehv_substation() {
        return name_of_ehv_substation;
    }

    public void setName_of_ehv_substation(String name_of_ehv_substation) {
        this.name_of_ehv_substation = name_of_ehv_substation;
    }
    public String getCode_of_ehv_substation() {
        return code_of_ehv_substation;
    }

    public void setCode_of_ehv_substation(String code_of_ehv_substation) {
        this.code_of_ehv_substation = code_of_ehv_substation;
    }

    public String getFeeder_survey_type() {
        return feeder_survey_type;
    }

    public void setFeeder_survey_type(String feeder_survey_type) {
        this.feeder_survey_type = feeder_survey_type;
    }

    public String getCode_of_region() {
        return code_of_region;
    }

    public void setCode_of_region(String code_of_region) {
        this.code_of_region = code_of_region;
    }

    public String getCode_of_circle() {
        return code_of_circle;
    }

    public void setCode_of_circle(String code_of_circle) {
        this.code_of_circle = code_of_circle;
    }

    public String getCode_of_division() {
        return code_of_division;
    }

    public void setCode_of_division(String code_of_division) {
        this.code_of_division = code_of_division;
    }

    public String getName_of_distribution_center() {
        return name_of_distribution_center;
    }

    public void setName_of_distribution_center(String name_of_distribution_center) {
        this.name_of_distribution_center = name_of_distribution_center;
    }

    public String getCode_of_distribution_center() {
        return code_of_distribution_center;
    }

    public void setCode_of_distribution_center(String code_of_distribution_center) {
        this.code_of_distribution_center = code_of_distribution_center;
    }

    public String getCode_of_33_kv_feeder() {
        return code_of_33_kv_feeder;
    }

    public void setCode_of_33_kv_feeder(String code_of_33_kv_feeder) {
        this.code_of_33_kv_feeder = code_of_33_kv_feeder;
    }

    public String getName_of_33_kv_feeder() {
        return name_of_33_kv_feeder;
    }

    public void setName_of_33_kv_feeder(String name_of_33_kv_feeder) {
        this.name_of_33_kv_feeder = name_of_33_kv_feeder;
    }

//    public String getName_of_33_11_kv_substation() {
//        return name_of_33_11_kv_substation;
//    }
//
//    public void setName_of_33_11_kv_substation(String name_of_33_11_kv_substation) {
//        this.name_of_33_11_kv_substation = name_of_33_11_kv_substation;
//    }

    public String getCategory_of_11_kv_feeder() {
        return category_of_11_kv_feeder;
    }

    public void setCategory_of_11_kv_feeder(String category_of_11_kv_feeder) {
        this.category_of_11_kv_feeder = category_of_11_kv_feeder;
    }

    public String getCode_of_11_kv_feeder() {
        return code_of_11_kv_feeder;
    }

    public void setCode_of_11_kv_feeder(String code_of_11_kv_feeder) {
        this.code_of_11_kv_feeder = code_of_11_kv_feeder;
    }

    public String getName_of_11_kv_feeder() {
        return name_of_11_kv_feeder;
    }

    public void setName_of_11_kv_feeder(String name_of_11_kv_feeder) {
        this.name_of_11_kv_feeder = name_of_11_kv_feeder;
    }

    public String getSearch_33KV_feeder() {
        return search_33KV_feeder;
    }

    public void setSearch_33KV_feeder(String search_33KV_feeder) {
        this.search_33KV_feeder = search_33KV_feeder;
    }

    public String getSearch_11KV_feeder() {
        return search_11KV_feeder;
    }

    public void setSearch_11KV_feeder(String search_11KV_feeder) {
        this.search_11KV_feeder = search_11KV_feeder;
    }

    public Integer getSearch_type() {
        return search_type;
    }

    public void setSearch_type(Integer search_type) {
        this.search_type = search_type;
    }

    public String getFeeder_33_kv_user() {
        return feeder_33_kv_user;
    }

    public void setFeeder_33_kv_user(String feeder_33_kv_user) {
        this.feeder_33_kv_user = feeder_33_kv_user;
    }

    public String getFeeder_33_kv_assigned_on() {
        return feeder_33_kv_assigned_on;
    }

    public void setFeeder_33_kv_assigned_on(String feeder_33_kv_assigned_on) {
        this.feeder_33_kv_assigned_on = feeder_33_kv_assigned_on;
    }

    public String getFeeder_11_kv_user() {
        return feeder_11_kv_user;
    }

    public void setFeeder_11_kv_user(String feeder_11_kv_user) {
        this.feeder_11_kv_user = feeder_11_kv_user;
    }

    public String getFeeder_11_kv_assigned_on() {
        return feeder_11_kv_assigned_on;
    }

    public void setFeeder_11_kv_assigned_on(String feeder_11_kv_assigned_on) {
        this.feeder_11_kv_assigned_on = feeder_11_kv_assigned_on;
    }

    public String getUser_name_33_kv() {
        return user_name_33_kv;
    }

    public void setUser_name_33_kv(String user_name_33_kv) {
        this.user_name_33_kv = user_name_33_kv;
    }

    public String getUser_name_11_kv() {
        return user_name_11_kv;
    }

    public void setUser_name_11_kv(String user_name_11_kv) {
        this.user_name_11_kv = user_name_11_kv;
    }

    public Integer getFeederuserid_33_kv() {
        return feederuserid_33_kv;
    }

    public void setFeederuserid_33_kv(Integer feederuserid_33_kv) {
        this.feederuserid_33_kv = feederuserid_33_kv;
    }

    public Integer getFeederuserid_11_kv() {
        return feederuserid_11_kv;
    }

    public void setFeederuserid_11_kv(Integer feederuserid_11_kv) {
        this.feederuserid_11_kv = feederuserid_11_kv;
    }

    public String getCompletion_request() {
        return completion_request;
    }

    public void setCompletion_request(String completion_request) {
        this.completion_request = completion_request;
    }

    public String getCompletion_request_date() {
        return completion_request_date;
    }

    public void setCompletion_request_date(String completion_request_date) {
        this.completion_request_date = completion_request_date;
    }

    public Integer getIs_completed() {
        return is_completed;
    }

    public void setIs_completed(Integer is_completed) {
        this.is_completed = is_completed;
    }

    public Integer getPage_no() {
        return page_no;
    }

    public void setPage_no(Integer page_no) {
        this.page_no = page_no;
    }

    public Integer getPage_size() {
        return page_size;
    }

    public void setPage_size(Integer page_size) {
        this.page_size = page_size;
    }

    public Long getRow_no() {
        return row_no;
    }

    public void setRow_no(Long row_no) {
        this.row_no = row_no;
    }

    public Long getTotal_rows() {
        return total_rows;
    }

    public void setTotal_rows(Long total_rows) {
        this.total_rows = total_rows;
    }
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
}
