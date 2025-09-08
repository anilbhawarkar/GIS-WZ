package com.anilscript.GetAPIwz.hierarchy;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OfficeHierarchyRepository extends JpaRepository<OfficeHierarchy, Long> {
    List<OfficeHierarchy> findByParentIsNull(); // root nodes (Regions)
}
