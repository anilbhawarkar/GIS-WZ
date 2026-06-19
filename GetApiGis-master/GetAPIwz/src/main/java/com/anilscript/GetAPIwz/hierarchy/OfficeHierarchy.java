package com.anilscript.GetAPIwz.hierarchy;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "office_hierarchy")
@Data
public class OfficeHierarchy {
    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long locationCode;

    private String locationName;   // Region, Circle, Division, DC etc.

    private String type;   // e.g., REGION / CIRCLE / DIVISION / DC

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_id")
    private OfficeHierarchy parent;

    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OfficeHierarchy> children = new ArrayList<>();
}
