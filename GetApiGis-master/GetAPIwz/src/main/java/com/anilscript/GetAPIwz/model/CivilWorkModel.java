package com.anilscript.GetAPIwz.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;


@Entity
@Table(name = "civil_work")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CivilWorkModel
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Auto primary key

    @Column(name = "work_type")
    private String workType;

    @Column(name = "work_name")
    private String workName;

    @Column(name = "details")
    private String details;

    @Column(name = "estimate_number")
    private String estimateNumber;

    @Column(name = "completion_date")
    private LocalDate completionDate;

    // Store only the file path or URL, not the actual image data
    @Column(name = "building_image")
    private String buildingImagePath;

    // ✅ Foreign key reference to OfficeGeoMaster
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "office_geo_id", referencedColumnName = "id")
    @JsonBackReference
    private OfficeGeoMaster officeGeoMaster;

//    @ManyToOne(fetch = FetchType.LAZY)
//    @JoinColumn(name = "office_geo_id", referencedColumnName = "id")
//    private OfficeGeoMaster officeGeoMaster;

//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id; // Auto primary key
//
//    @Column(name = "work_type")
//    private String workType;
//
//    @Column(name = "work_name")
//    private String workName;
//
//    @Column(name = "estimate_number")
//    private String estimateNumber;
//
//    @Column(name = "completion_date")
//    private LocalDate completionDate;
//
//    // Store only the file path or URL, not the actual image data
//    @Column(name = "building_image")
//    private String buildingImagePath;

}
