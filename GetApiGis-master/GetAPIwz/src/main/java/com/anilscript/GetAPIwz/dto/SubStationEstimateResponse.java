package com.anilscript.GetAPIwz.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SubStationEstimateResponse {
    private String region;
    private String circle;
    private String division;
    private String substationCode;
    private String substationName;
    private String estimateNumber;
    private String latitude;
    private String longitude;
}
