package com.anilscript.GetAPIwz.controller;

import com.anilscript.GetAPIwz.model.NewUpdateEstimateModel;
import com.anilscript.GetAPIwz.model.SubStation;
import com.anilscript.GetAPIwz.model.SubStationMaster;
import com.anilscript.GetAPIwz.model.UpdateEstimateModel;
import com.anilscript.GetAPIwz.service.SubStationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")

public class SubStationController {

    @Autowired
    private SubStation subStation;

    @Autowired
    private SubStationService subStationService;


    @GetMapping("/allsubstation")
    public List<SubStationMaster> getAllSubStation()
    {
        System.out.println("in getallsubstation");
        return subStationService.getAllSubStation();
    }

    @PostMapping("/updateestimate_")
    public String updateEstimate(@RequestBody NewUpdateEstimateModel model)
    {
        model.setCreatedOn(LocalDateTime.now());

        System.out.println(model.toString());


//        new procedure for estimate update
//        String Sql = """
//            INSERT INTO electric.estimate_details_list(structure, estimateno)
//            VALUES (?, ?)
//        """;
//        int status = jdbcTemplateObject.update(Sql,model.getStructure(),model.getEstimateNo());
//        System.out.println("Status" + status);


        return "Estimate detail updated successfully!";
    }


}
