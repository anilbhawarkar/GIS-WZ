package com.anilscript.GetAPIwz.repository;

import com.anilscript.GetAPIwz.model.NewUpdateEstimateModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EstimateRepository extends JpaRepository<NewUpdateEstimateModel, Long> {
}
