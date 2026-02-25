package com.anilscript.GetAPIwz.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Entity
@Table(name = "division_master", schema = "auth")
@Getter
@Setter
public class DivisionMaster {

    @Id
    @Column(name = "divisionid")
    private int divisionId;

    @Column(name = "divisionname")
    private String divisionName;

    @Column(name = "divisioncode")
    private String divisionCode;

    @Column(name = "circlecode")
    private String circleCode;

    @Column(name = "circleid")
    private int circleId;
}
