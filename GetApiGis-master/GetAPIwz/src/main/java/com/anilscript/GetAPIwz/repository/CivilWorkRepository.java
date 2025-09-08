package com.anilscript.GetAPIwz.repository;
import com.anilscript.GetAPIwz.model.CivilWorkModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CivilWorkRepository extends JpaRepository<CivilWorkModel, Long> {
}
