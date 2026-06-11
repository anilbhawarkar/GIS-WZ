package com.anilscript.GetAPIwz.service;

import com.anilscript.GetAPIwz.dto.CivilWorkOfficeDTO;
import com.anilscript.GetAPIwz.model.CivilWorkModel;
import com.anilscript.GetAPIwz.model.OfficeGeoMaster;
import com.anilscript.GetAPIwz.repository.CivilWorkRepository;
import com.anilscript.GetAPIwz.repository.OfficeGeoMasterRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CivilWorkService {

    private final CivilWorkRepository civilWorkRepository;
    private final OfficeGeoMasterRepository officeGeoMasterRepository;


    public CivilWorkService(CivilWorkRepository civilWorkRepository, OfficeGeoMasterRepository officeGeoMasterRepository) {
        this.civilWorkRepository = civilWorkRepository;
        this.officeGeoMasterRepository = officeGeoMasterRepository;
    }

    public CivilWorkModel createCivilWork(CivilWorkModel civilWork, Long officeGeoId) {
        OfficeGeoMaster office = officeGeoMasterRepository.findById(officeGeoId)
                .orElseThrow(() -> new RuntimeException("OfficeGeoMaster not found"));

        civilWork.setOfficeGeoMaster(office);
        return civilWorkRepository.save(civilWork);
    }

//    // Save a new civil work entry
//    public CivilWorkModel createCivilWork(CivilWorkModel civilWork, Long officeGeoId) {
//        Optional<OfficeGeoMaster> office = officeGeoMasterRepository.findById(officeGeoId);
//        if (office.isEmpty()) {
//            throw new RuntimeException("OfficeGeoMaster with id " + officeGeoId + " not found");
//        }
//        civilWork.setOfficeGeoMaster(office.get());
//        return civilWorkRepository.save(civilWork);
//    }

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
    // ✅ Edit / Update Civil Work
    public CivilWorkModel updateCivilWork(Long id, CivilWorkModel updatedCivilWork, Long officeGeoId) {
        System.out.println("id ="+id);
        System.out.println("update civil work model values: "+updatedCivilWork.toString());
        System.out.println("office geo id: "+officeGeoId);
        CivilWorkModel existing = civilWorkRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("CivilWork not found with id: " + id));

        // Update basic fields
        existing.setWorkType(updatedCivilWork.getWorkType());
        existing.setWorkName(updatedCivilWork.getWorkName());
        existing.setEstimateNumber(updatedCivilWork.getEstimateNumber());
        existing.setCompletionDate(updatedCivilWork.getCompletionDate());
        existing.setTaskImagePath(updatedCivilWork.getTaskImagePath());

        // If office ID is provided, update foreign key too
        if (officeGeoId != null) {
            OfficeGeoMaster office = officeGeoMasterRepository.findById(officeGeoId)
                    .orElseThrow(() -> new RuntimeException("OfficeGeoMaster not found with id: " + officeGeoId));
            existing.setOfficeGeoMaster(office);
        }

        return civilWorkRepository.save(existing);
    }

//    public List<CivilWorkOfficeDTO> getCivilWorkWithOffice() {
//        return civilWorkRepository.findCivilWorkWithOfficeDetails();
//    }

    public List<CivilWorkOfficeDTO> getCivilWorkWithOffice(String circleCode) {
        return civilWorkRepository.findCivilWorkWithOfficeDetails(circleCode);
    }

    public List<CivilWorkOfficeDTO> getCivilWorkByCircleCode(String circleCode) {
        return civilWorkRepository.findCivilWorkWithOfficeDetails(circleCode);
    }

    public List<Object> getCivilWorks() {
        return civilWorkRepository.findAllTasts().stream().toList();
    }

    public List<CivilWorkOfficeDTO> getCivilWorkTasks() {
        return civilWorkRepository.findCivilWorkTasks();
    }


}
