package com.anilscript.GetAPIwz.model;

import lombok.Data;

@Data
public class FeederSurveyReturnModel {
    public Integer _tagged_duplicate_id;
    public String _duplicate_33kv_feeder;
    public String _duplicate_11kv_feeder;
    public String _duplicate_lt_feeder;
    public Integer _o_response_id;

    public Integer get_tagged_duplicate_id() {
        return _tagged_duplicate_id;
    }

    public void set_tagged_duplicate_id(Integer _tagged_duplicate_id) {
        this._tagged_duplicate_id = _tagged_duplicate_id;
    }

    public String get_duplicate_33kv_feeder() {
        return _duplicate_33kv_feeder;
    }

    public void set_duplicate_33kv_feeder(String _duplicate_33kv_feeder) {
        this._duplicate_33kv_feeder = _duplicate_33kv_feeder;
    }

    public String get_duplicate_11kv_feeder() {
        return _duplicate_11kv_feeder;
    }

    public void set_duplicate_11kv_feeder(String _duplicate_11kv_feeder) {
        this._duplicate_11kv_feeder = _duplicate_11kv_feeder;
    }

    public String get_duplicate_lt_feeder() {
        return _duplicate_lt_feeder;
    }

    public void set_duplicate_lt_feeder(String _duplicate_lt_feeder) {
        this._duplicate_lt_feeder = _duplicate_lt_feeder;
    }

    public Integer get_o_response_id() {
        return _o_response_id;
    }

    public void set_o_response_id(Integer _o_response_id) {
        this._o_response_id = _o_response_id;
    }
}
