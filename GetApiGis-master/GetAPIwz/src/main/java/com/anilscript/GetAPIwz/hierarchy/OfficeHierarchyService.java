package com.anilscript.GetAPIwz.hierarchy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OfficeHierarchyService {
    @Autowired
    private OfficeHierarchyRepository officeHierarchyRepository;

    public List<OfficeHierarchyDTO> getHierarchy() {
        List<OfficeHierarchy> roots = officeHierarchyRepository.findByParentIsNull();
        return roots.stream().map(this::mapToDTO).toList();
    }

    private OfficeHierarchyDTO mapToDTO(OfficeHierarchy office) {
        return new OfficeHierarchyDTO(
                office.getLocationCode(),
                office.getLocationName(),
                office.getType(),
                office.getChildren().stream().map(this::mapToDTO).toList()
        );
    }
}
