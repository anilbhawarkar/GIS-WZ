package com.anilscript.GetAPIwz.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "estimate_details_list", schema = "electric")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class NewUpdateEstimateModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "structure_type")
    private String structureType;

    @Column(name = "structure_Code")
    private String structureCode;

    @Column(name = "estimateno")
    private String estimateNo;

    @Column(name = "created_on", insertable = false, updatable = false)
    private LocalDateTime createdOn;

//    @PrePersist
//    protected void onCreate() {
//        this.createdOn = LocalDateTime.now();
//    }
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    @Column(name = "structure")
//    private String structure;
//
//    @Column(name = "estimateno")
//    private String estimateNo;
//
//    @Column(name = "created_on", insertable = false, updatable = false)
//    private LocalDateTime createdOn;
//
//
//    // ===== Lifecycle hooks to auto-manage timestamps =====
//    @PrePersist
//    protected void onCreate() {
//        createdOn = LocalDateTime.now();
//    }


}
