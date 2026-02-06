package com.anilscript.GetAPIwz.controller;

import com.anilscript.GetAPIwz.model.NewUpdateEstimateModel;
import com.anilscript.GetAPIwz.model.SubStation;
import com.anilscript.GetAPIwz.model.SubStationMaster;
import com.anilscript.GetAPIwz.model.UpdateEstimateModel;
import com.anilscript.GetAPIwz.service.SubStationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")

public class SubStationController {

    @Autowired
    private SubStation subStation;

    @Autowired
    private SubStationService subStationService;


//    @GetMapping("/allsubstation")
//    public List<SubStationMaster> getAllSubStation()
//    {
//        System.out.println("in getallsubstation");
//        return subStationService.getAllSubStation();
//    }

    @PostMapping("/updateestimate_")
    public String updateEstimate(@RequestBody NewUpdateEstimateModel model)
    {
        model.setCreatedOn(LocalDateTime.now());

        System.out.println(model.toString());

        return "Estimate detail updated successfully!";
    }

    @GetMapping("/reports/estimates")
    public ResponseEntity<?> getSubStationsWithEstimates() {

        Map<String, Object> response = new HashMap<>();
        response.put("status", "SUCCESS");
        response.put("timestamp", LocalDateTime.now());
        response.put("data", subStationService.getSubStationEstimates());
        response.put("message", "Substations with tagged estimates fetched successfully");

        return ResponseEntity.ok(response);
    }

}
