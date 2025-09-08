package com.anilscript.GetAPIwz.service;

import com.anilscript.GetAPIwz.model.CivilWorkModel;
import com.anilscript.GetAPIwz.model.OfficeGeoMaster;
import com.anilscript.GetAPIwz.repository.CivilWorkRepository;
import com.anilscript.GetAPIwz.repository.OfficeGeoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;


@Service
public class CivilWorkService {

    private final CivilWorkRepository civilWorkRepository;
    private final OfficeGeoRepository officeGeoMasterRepository;

    public CivilWorkService(CivilWorkRepository civilWorkRepository, OfficeGeoRepository officeGeoMasterRepository) {
        this.civilWorkRepository = civilWorkRepository;
        this.officeGeoMasterRepository = officeGeoMasterRepository;
    }

    // Save a new civil work entry
    public CivilWorkModel createCivilWork(CivilWorkModel civilWork, Long officeGeoId) {
        Optional<OfficeGeoMaster> office = officeGeoMasterRepository.findById(officeGeoId);
        if (office.isEmpty()) {
            throw new RuntimeException("OfficeGeoMaster with id " + officeGeoId + " not found");
        }
        civilWork.setOfficeGeoMaster(office.get());
        return civilWorkRepository.save(civilWork);
    }

    // Get all civil works
    public List<CivilWorkModel> getAllCivilWorks() {
        return civilWorkRepository.findAll();
    }

    // Get civil works by office id
    public List<CivilWorkModel> getCivilWorksByOffice(Long officeGeoId) {
        return civilWorkRepository.findAll().stream()
                .filter(cw -> cw.getOfficeGeoMaster() != null && cw.getOfficeGeoMaster().getId().equals(officeGeoId))
                .toList();
    }
}
