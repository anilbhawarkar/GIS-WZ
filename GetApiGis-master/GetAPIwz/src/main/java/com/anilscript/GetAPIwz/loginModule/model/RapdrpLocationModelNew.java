package com.anilscript.GetAPIwz.loginModule.model;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
@Getter
@Setter
public class RapdrpLocationModelNew {
    public Integer LocationId;
    public String code_of_region;
    public String name_of_region;
    public String name_of_circle;
    public String code_of_circle;
    public String name_of_division;
    public String code_of_division;
    public String name_of_distribution_center;
    public String code_of_distribution_center;
    public List<String> code_of_feeder;
    public Integer feeder_type;
}

