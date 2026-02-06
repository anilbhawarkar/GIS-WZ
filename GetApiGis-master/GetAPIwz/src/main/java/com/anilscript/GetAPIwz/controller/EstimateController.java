package com.anilscript.GetAPIwz.controller;

import com.anilscript.GetAPIwz.model.NewUpdateEstimateModel;
import com.anilscript.GetAPIwz.service.EstimateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class EstimateController {

    @Autowired
    private EstimateService estimateService;

    static EstimateController createEstimateController() {
        return new EstimateController();
    }

    @PostMapping("/updateestimate")
    public ResponseEntity<?> updateEstimate(@RequestBody NewUpdateEstimateModel model) {


        if (model.getEstimateNo() == null || model.getEstimateNo().isBlank()) {
            return ResponseEntity.badRequest()
                    .body("Estimate Number is required for update");
        }

        estimateService.updateEstimate(model);
        return ResponseEntity.ok(Map.of("message", "Estimate updated successfully"));
    }

    @GetMapping("/getestimatelist")
    public ResponseEntity<?> getDataEstimate(@RequestParam String estimateno)
    {
        if (estimateno == null || estimateno.isBlank())
        {
            return ResponseEntity.badRequest()
                    .body("Estimate Number not found");
        }
        List<Map<String, Object>> data = estimateService.getDataEstimate(estimateno);
        return ResponseEntity.ok(data);
    }

    @GetMapping("/report/estimateupdate")
    public ResponseEntity<?> getEstimateReport()
    {
        List<Map<String, Object>> data = estimateService.getEstimateReport();
        return ResponseEntity.ok(data);
    }

}
