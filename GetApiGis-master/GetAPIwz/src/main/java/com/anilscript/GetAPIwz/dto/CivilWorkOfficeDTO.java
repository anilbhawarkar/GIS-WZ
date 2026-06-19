package com.anilscript.GetAPIwz.dto;


import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class CivilWorkOfficeDTO {
    private Long id;
    private String workName;
    private String workType;
    private String estimateNumber;
    private LocalDate completionDate;
    private String taskImagePath;

    private String nameOfLocation;
    private String circle;
    private String circleCode;
    private String division;
    private String region;
    private Double lat;
    private Double lng;

}
