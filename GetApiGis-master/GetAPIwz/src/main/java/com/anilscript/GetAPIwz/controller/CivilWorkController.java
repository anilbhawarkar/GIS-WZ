package com.anilscript.GetAPIwz.controller;
import com.anilscript.GetAPIwz.model.CivilWorkModel;
import com.anilscript.GetAPIwz.service.CivilWorkService;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/civilworks")
@CrossOrigin(origins = "*")
public class CivilWorkController {

    private final CivilWorkService civilWorkService;

    public CivilWorkController(CivilWorkService civilWorkService) {
        this.civilWorkService = civilWorkService;
    }

    // ✅ Create new civil work with office foreign key
    @PostMapping("/create/{officeGeoId}")
    public CivilWorkModel createCivilWork(@PathVariable Long officeGeoId, @RequestBody CivilWorkModel civilWork)
    {
        System.out.println("In create civil work and office Id is"+officeGeoId +"and civil work model is : "+civilWork.toString());
        return civilWorkService.createCivilWork(civilWork, officeGeoId);
    }

    // ✅ Get all civil works
    @GetMapping("/all")
    public List<CivilWorkModel> getAllCivilWorks() {
        return civilWorkService.getAllCivilWorks();
    }

    // ✅ Get all civil works by specific office
    @GetMapping("/office/{officeGeoId}")
    public List<CivilWorkModel> getCivilWorksByOffice(@PathVariable Long officeGeoId) {
        return civilWorkService.getCivilWorksByOffice(officeGeoId);
    }
}

