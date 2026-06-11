package com.anilscript.GetAPIwz.Interfaces;

import com.anilscript.GetAPIwz.model.NewUpdateEstimateModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EstimateRepositoryInterface extends JpaRepository<NewUpdateEstimateModel, Long> {
}
