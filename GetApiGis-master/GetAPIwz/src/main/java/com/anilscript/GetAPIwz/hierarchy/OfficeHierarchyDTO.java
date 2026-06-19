package com.anilscript.GetAPIwz.hierarchy;


import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class OfficeHierarchyDTO {
    private Long id;
    private String name;
    private String type;
    private List<OfficeHierarchyDTO> children;

    public OfficeHierarchyDTO(Long id, String name, String type, List<OfficeHierarchyDTO> children) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.children = children;
    }
}
