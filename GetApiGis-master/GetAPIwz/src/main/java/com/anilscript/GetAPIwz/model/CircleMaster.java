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
@Table(name = "circle_master", schema = "auth")
@Getter
@Setter
public class CircleMaster {
    @Id
    @Column(name="circleid")
    private int circleId;

    @Column(name="stateid")
    private int stateId;

    @Column(name = "circlename")
    private String circleName;

    @Column(name = "regionid")
    private int regionId;

    @Column(name = "circlecode")
    private String circleCode;

    @Column(name = "regioncode")
    private String regionCode;

}
