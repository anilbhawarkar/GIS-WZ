package com.anilscript.GetAPIwz.hierarchy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/newhierarchy")
public class OfficeHierarchyController {

    @Autowired
    private OfficeHierarchyService officeHierarchyService;

    @GetMapping
    public ResponseEntity<List<OfficeHierarchyDTO>> getHierarchy() {
        return ResponseEntity.ok(officeHierarchyService.getHierarchy());
    }
}