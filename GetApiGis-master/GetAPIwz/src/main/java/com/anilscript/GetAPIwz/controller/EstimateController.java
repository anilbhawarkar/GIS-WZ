package com.anilscript.GetAPIwz.controller;

import com.anilscript.GetAPIwz.exception.ResourceNotFoundException;
import com.anilscript.GetAPIwz.model.NewUpdateEstimateModel;
import com.anilscript.GetAPIwz.model.SupportStructureModel;
import com.anilscript.GetAPIwz.service.EstimateService;
import com.anilscript.GetAPIwz.service.EstimateSummaryService;
import com.anilscript.GetAPIwz.service.RapdrpService;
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

    @Autowired
    private EstimateSummaryService summaryService;

    @Autowired
    RapdrpService rapdrpService;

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



    @GetMapping("/report/getdataestimate")
    public ResponseEntity<?> getDataEstimateReport(@RequestParam String estimateno)
    {
        if (estimateno == null || estimateno.isBlank())
        {
            return ResponseEntity.badRequest()
                    .body("Estimate Number not found");
        }
        List<Map<String, Object>> data = estimateService.getDataEstimate(estimateno);
        return ResponseEntity.ok(data);
    }


    @GetMapping("/report/estimateupdatedcircle")
    public ResponseEntity<?> reportEstimateUpdatedCircle()
    {
        List<Map<String, Object>> data = estimateService.reportEstimateUpdatedCircle();
        return ResponseEntity.ok(data);
    }

  @GetMapping("/report/estimateupdateddivision")
  public ResponseEntity<?> reportEstimateUpdatedDivision()
  {
    List<Map<String, Object>> data = estimateService.reportEstimateUpdatedDivision();
    return ResponseEntity.ok(data);
  }


  @GetMapping("/summary/chart")
  public ResponseEntity<?> getChartSummary(
    @RequestParam(required = false) String circle,
    @RequestParam(required = false) String division,
    @RequestParam(required = false) String dc) {

    System.out.println("circle=" + circle +", division="+ ", dc="+dc);
    return ResponseEntity.ok(
      summaryService.getChartSummary(circle, division, dc)
    );

  }

//    @GetMapping("/report/getdataestimateandcircle")
//    public List<SupportStructureModel> GetDataEstimateNumber(@RequestParam String estimateno,
//                                                             @RequestParam String circleId) {
//
//        List<SupportStructureModel> data = rapdrpService.GetDataFromCircleCodeAndEstimateNumber(estimateno, circleId);
//
//        if (data == null || data.isEmpty()) {
//            throw new ResourceNotFoundException("No Records found for given Estimate Number: " + estimateno);
//        }
//        return data;
////        return rapdrpService.GetDataFromCircleCodeAndEstimateNumber(estimateno, circleId);
//    }
//
//    @GetMapping("/report/getdataestimate")
//    public List<SupportStructureModel> GetDataEstimateNumber(@RequestParam String estimateno) {
//
//        List<SupportStructureModel> data = rapdrpService.GetDataFromCircleCodeAndEstimateNumber(estimateno);
//
//        if (data == null || data.isEmpty()) {
//            throw new ResourceNotFoundException("No Records found for given Estimate Number: " + estimateno);
//        }
//        return data;
////        return rapdrpService.GetDataFromCircleCodeAndEstimateNumber(estimateno, circleId);
//    }
}
