package com.anilscript.GetAPIwz.controller;

import com.anilscript.GetAPIwz.model.NewUpdateEstimateModel;
import com.anilscript.GetAPIwz.service.EstimateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class EstimateController {

    @Autowired
    private EstimateService estimateService;

    @PostMapping("/updateestimate")
    public ResponseEntity<?> updateEstimate(@RequestBody NewUpdateEstimateModel model) {


        if (model.getEstimateNo() == null || model.getEstimateNo().isBlank()) {
            return ResponseEntity.badRequest()
                    .body("Estimate Number is required for update");
        }

        estimateService.updateEstimate(model);
        return ResponseEntity.ok(Map.of("message", "Estimate updated successfully"));
    }

//    @PostMapping("/updateestimate")
//    public Object updateEstimate(@RequestBody NewUpdateEstimateModel model) {
//
//        if (model.getEstimateNo() == null) {
//            return ResponseEntity.badRequest()
//                    .body("Estimate Number is required for update");
//        }
//        return estimateService.updateEstimate(model);
//
//    }
//        estimateService.updateEstimate(model);
//        return ResponseEntity.ok("Estimate detail updated successfully!");
//    }

//    @PostMapping("/updateestimate")
//    public String updateEstimate(@RequestBody NewUpdateEstimateModel model)
//    {
//        System.out.println(model.toString());
//
//        String status = estimateService.updateEstimate(model);
//        System.out.println("Status = "+status);
//
//        return "Estimate detail updated successfully!";
//    }
}
//        //        new procedure for estimate update
//        String Sql2 = """
//            INSERT INTO electric.estimate_details_list(structure_type, structure_code, estimateno)
//            VALUES (?, ?,?)
//        """;
//        int status2 = jdbcTemplateObject.update(Sql2,model.getStructureType(),model.getStructureCode(),model.getEstimateNo());
//        System.out.println("Status" + status2);