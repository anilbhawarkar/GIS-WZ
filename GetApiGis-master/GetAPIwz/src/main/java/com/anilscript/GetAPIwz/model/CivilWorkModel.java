package com.anilscript.GetAPIwz.model;
import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "civil_work", schema = "mpwz")
@Getter
@Setter

public class CivilWorkModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // Auto primary key

    @Column(name = "work_type")
    private String workType;

    @Column(name = "work_name")
    private String workName;

    @Column(name = "estimate_number")
    private String estimateNumber;

    @Column(name = "completion_date")
    private LocalDate completionDate;

    // Store only the file path or URL, not the actual image data
    @Column(name = "task_image_path")
    private String taskImagePath;

    // ✅ Foreign key reference to OfficeGeoMaster
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "office_geo_id", referencedColumnName = "id")
    @JsonBackReference
//    @Column(name = "office_geo_id")
    private OfficeGeoMaster officeGeoMaster;


}
