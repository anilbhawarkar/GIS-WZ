package com.anilscript.GetAPIwz.controller;
import com.anilscript.GetAPIwz.exception.InvalidInputException;
import com.anilscript.GetAPIwz.exception.ResourceNotFoundException;
import com.anilscript.GetAPIwz.loginModule.model.RapdrpLocationModelNew;
import com.anilscript.GetAPIwz.loginModule.repository.UserRepository;
import com.anilscript.GetAPIwz.model.*;
import com.anilscript.GetAPIwz.repository.RapdrpRepository;
import com.anilscript.GetAPIwz.service.RapdrpService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@RestController
@CrossOrigin(origins = "*")
public class RapdrpController {

    @Autowired
    RapdrpService rapdrpService;

    @Autowired
    UserRepository userRepository;

    @Autowired
    RapdrpRepository rapdrpRespository;

    private static final Logger logger = LoggerFactory.getLogger(RapdrpController.class);

    @GetMapping("/circles")
    public ResponseEntity<List<CircleMaster>> getCircleList(@RequestParam String regionCode) {
        final String methodName = "getCircleList()";
        logger.info("{}  called for region code : {}", methodName, regionCode);

        // input validation
        if (regionCode == null || regionCode.trim().isEmpty()) {
            throw new InvalidInputException("Region code can not be empty");
        }

        logger.info("Fetching circles for region code: {}", regionCode);

        List<CircleMaster> circleList = rapdrpService.getCircleList(regionCode);

        // checking for circle list is not empty
        if (circleList == null || circleList.isEmpty()) {
            throw new ResourceNotFoundException("No circle found for region code: " + regionCode);
        }
        return ResponseEntity.ok(circleList);
    }


    @RequestMapping("/divisions")
    public ResponseEntity<List<DivisionMaster>> getDivisionList(@RequestParam String circleCode) {
        final String methodName = "getDivisionList()";
        logger.info(methodName + "is called for circle code :" + circleCode);

        // input validation
        if (circleCode == null || circleCode.isEmpty()) {
            throw new InvalidInputException("Circle code can not be empty");
        }

        logger.info(methodName + " Fetching divisions for circle code: " + circleCode);

        List<DivisionMaster> divisionList = rapdrpService.getDivisionList(circleCode);

        if (divisionList == null || divisionList.isEmpty()) {
            throw new ResourceNotFoundException("No Division found for circle code:" + circleCode);
        }
        return ResponseEntity.ok(divisionList);
    }


    @GetMapping("/dc")
    public List<DistributionCenterMaster> getDcListByDivision(@RequestParam String divisionCode) {
        final String methodName = "getDcListByDivision()";
        logger.info(methodName + "is called for division code: " + divisionCode);

        // input validation
        if (divisionCode == null || divisionCode.isEmpty()) {
            throw new InvalidInputException("Division code can not be empty");
        }

        logger.info(methodName + "Fetching Distribution center for division code: " + divisionCode);


        List<DistributionCenterMaster> dcList = rapdrpService.getDcListByDivision(divisionCode);

        if (dcList == null || dcList.isEmpty()) {
            throw new ResourceNotFoundException("No Distribution Center found for division code: " + divisionCode);
        }
        return dcList;
    }


    @PostMapping("/getdashboardsearch")
    public List<Dashboard> getDashboardSearch(@RequestBody RapdrpLocationModel feederSearch) {
        final String methodName = "getDashboardSearch()";
        logger.info(methodName + " called for parameter :" + feederSearch.toString());

        if (feederSearch == null) {
            throw new InvalidInputException("Given parameters are null");
        }
        List<Dashboard> dashboards = rapdrpService.getDashboardSearch(feederSearch);

        if (dashboards == null || dashboards.isEmpty()) {
            throw new ResourceNotFoundException("No Dashboard found for parameter:" + feederSearch.toString());
        }
        return dashboards;
    }

    @PostMapping("/getdtrcapacitywisecount")
    public List<FeederDtrCapacity> getDtrCapacityWiseCount(@RequestBody RapdrpLocationModel feederSearch) {
        final String methodName = "getDtrCapacityWiseCount()";
        logger.info(methodName + " called for parameters: " + feederSearch);

        if (feederSearch == null) {
            throw new InvalidInputException("Given parameters are null");
        }

        List<FeederDtrCapacity> data = rapdrpService.getDtrCapacityWiseCount(feederSearch);

        if (data == null || data.isEmpty()) {
            throw new ResourceNotFoundException("DTR wise capacity wise count not found");
        }
        return data;
    }

    @PostMapping("/getsubstation")
    public List<MpSubStation> getSubStation(@RequestBody RapdrpLocationModel feederSearch) {
        final String methodName = "getSubStation()";
        logger.info(methodName + " called for parameter :" + feederSearch.toString());

        if (feederSearch == null) {
            throw new InvalidInputException("Given parameters are null");
        }

        List<MpSubStation> data = rapdrpService.getSubStation(feederSearch);

        if (data == null || data.isEmpty()) {
            throw new ResourceNotFoundException("No substation found for given parameters: " + feederSearch.toString());
        }
        return data;
    }

    @PostMapping("/getsubstationfromdc")
    public List<MpSubStation> getSubStation2(@RequestBody RapdrpLocationModel feederSearch) {
        final String methodName = "getSubStation()";
        logger.info(methodName + " called for parameter :" + feederSearch.toString());

        if (feederSearch == null) {
            throw new InvalidInputException("Given parameters are null");
        }

        List<MpSubStation> data = rapdrpService.getSubStation2(feederSearch);

        if (data == null || data.isEmpty()) {
            throw new ResourceNotFoundException("No substation found for given parameters: " + feederSearch.toString());
        }
        return data;
    }

    @PostMapping("/getfeedercountdashboard_11kv")
    public List<FeederSurveyCountModel> getFeederCountDashboard_11kv(@RequestBody SurveySearchModel feederSearch) {
        final String methodName = "getFeederCountDashboard_11kv()";
        logger.info(methodName + " called for parameter :" + feederSearch.toString());

        if (feederSearch == null) {
            throw new InvalidInputException("Given parameters are null");
        }

        List<FeederSurveyCountModel> data = rapdrpService.getFeederCountDashboard_11kv(feederSearch);

        if (data == null || data.isEmpty()) {
            throw new ResourceNotFoundException("Feeder count dashboard for 11kv not found for given parameters: " + feederSearch.toString());
        }
        return data;
    }

    @PostMapping("/getRapdrpDTRMapview")
    public Object getRapdrpDTRMapView(@RequestBody RapdrpLocationModel model) {
        final String methodName = "getRapdrpDTRMapView()";
        logger.info(methodName + " called for parameter :" + model.toString());

        if (model == null) {
            throw new InvalidInputException("Given parameters are null");
        }

        Object data = rapdrpService.getRapdrpDTRMapview(model);

        if (data == null) {
            throw new ResourceNotFoundException("No Mapview available for given parameters: " + model);
        }
        return data;
    }


    @PostMapping("/getRapdrpPole11kvMapview")
    public Object getRapdrpPole11kvMapview(@RequestBody RapdrpLocationModel model) {
        final String methodName = "getRapdrpPole11kvMapview()";
        logger.info("{} called for parameter {}", methodName, model);

        if (model == null) {
            throw new InvalidInputException("Given parameters are null");
        }

        Object data = rapdrpService.getRapdrpPole11kvMapview(model);

        if (data == null) {
            throw new ResourceNotFoundException("No Mapview available for given parameters: " + model);
        }
        return rapdrpService.getRapdrpPole11kvMapview(model);
    }

    //    for tripping
    @GetMapping("/tripping/getRapdrpDTRMapview")
    public Object getRapdrpDTRMapView2(@RequestParam String _code_of_feeder) {
        final String methodName = "getRapdrpDTRMapView()";
        logger.info(methodName + " called for parameter :" + _code_of_feeder);

        if (_code_of_feeder == null) {
            throw new InvalidInputException("Given feeder code is incorrect");
        }

        RapdrpLocationModel model = new RapdrpLocationModel();
        model.code_of_feeder = _code_of_feeder;
        model.type_of_feeder = 1;
        Object data = rapdrpService.getRapdrpDTRMapview(model);

        if (data == null) {
            throw new ResourceNotFoundException("No Mapview available for given parameters: " + model);
        }
        return data;
    }

    @GetMapping("/tripping/getRapdrpPole11kvMapview")
    public Object getRapdrpPole11kvMapview2(@RequestParam String _code_of_feeder) {
        final String methodName = "getRapdrpPole11kvMapview()";
        logger.info("{} called for parameter {}", methodName, _code_of_feeder);

        if (_code_of_feeder == null) {
            throw new InvalidInputException("Given feeder code is incorrect");
        }
        RapdrpLocationModel model = new RapdrpLocationModel();
        model.code_of_feeder = _code_of_feeder;
        model.type_of_feeder = 1;

        Object data = rapdrpService.getRapdrpPole11kvMapview(model);

        if (data == null) {
            throw new ResourceNotFoundException("No Mapview available for given parameters: " + model);
        }
        return rapdrpService.getRapdrpPole11kvMapview(model);
    }


    @GetMapping("/tripping/getRapdrp33kvSubstationMapview")
    public Object getRapdrp33kvSubstationMapview2(@RequestParam String _code_of_feeder) {
        final String methodName = "getRapdrpPole11kvMapview()";
        logger.info("{} called for parameter {}", methodName, _code_of_feeder);

        if (_code_of_feeder == null) {
            throw new InvalidInputException("Given feeder code is incorrect");
        }
        RapdrpLocationModel model = new RapdrpLocationModel();
        model.code_of_feeder = _code_of_feeder;
        model.type_of_feeder = 1;
        return rapdrpService.getRapdrp33kvSubstationMapview(model);
    }


    @PutMapping("/updateestimateno")
    public Object updateEstimateNo(@RequestBody UpdateEstimateModel model) {
        return rapdrpService.updateEstimateNo(model);
//        return "message: Estimate Number updated successfully"
    }


    @GetMapping("/getpoledata")
    public UpdateEstimateModel getPoleData(@RequestBody UpdateEstimateModel model) {
        return rapdrpService.getPoleData(model);
    }

    @GetMapping("/getdataestimate")
    public List<SupportStructureModel> getDataFromEstimateNo(@RequestParam String estimateno) {
        System.out.println("Estimate Number = " + estimateno);
        return rapdrpService.getDataFromEstimateNo(estimateno);
    }

    @GetMapping("/getdataestimateandcircle")
    public List<SupportStructureModel> GetDataFromCircleCodeAndEstimateNumber(@RequestParam String estimateno,
                                                                              @RequestParam String circleId) {

        List<SupportStructureModel> data = rapdrpService.GetDataFromCircleCodeAndEstimateNumber(estimateno, circleId);

        if (data == null || data.isEmpty()) {
            throw new ResourceNotFoundException("No Records found for given Estimate Number: " + estimateno);
        }
        return data;
//        return rapdrpService.GetDataFromCircleCodeAndEstimateNumber(estimateno, circleId);
    }

    @GetMapping("/getestimatenolist")
    public List<String> getEstimatenoList(@RequestParam String circleId) {
        List<String> estimatenoList = rapdrpService.getEstimateNoList(circleId);
        System.out.println(estimatenoList.size());
        return estimatenoList;
    }

    @PostMapping("/getfeedercountdashboard_33kv")
    public List<FeederSurveyCountModel> getFeederCountDashboard_33kv(@RequestBody SurveySearchModel feederSearch) {
        return this.rapdrpService.getFeederCountDashboard_33kv(feederSearch);
    }

    @PostMapping("/getdtrcapacitycount_feederlength")
    public List<feeder_Dtr_Capacity> getDtrCapacityCount_FeederLength(@RequestBody RapdrpLocationModel model) {
        return this.rapdrpService.getDtrCapacityCount_FeederLength(model);
    }

    @PostMapping("/getRapdrp33kvSubstationMapview")
    public Object getRapdrp33kvSubstationMapview(@RequestBody RapdrpLocationModel model) {
        return rapdrpService.getRapdrp33kvSubstationMapview(model);
    }

    @PostMapping("/getRapdrp132kvSubstationMapview")
    public Object getRapdrp132kvSubstationMapview(@RequestBody RapdrpLocationModel model) {
        return rapdrpService.getRapdrp132kvSubstationMapview(model);
    }

    @PostMapping("/getRapdrp33kvHTLineMapview")
    public Object getRapdrp33kvHTLineMapview(@RequestBody RapdrpLocationModel model) {
        return rapdrpService.getRapdrp33kvHTLineMapview(model);
    }

    @PostMapping("/getRapdrpPole33kvMapview")
    public Object getRapdrpPole33kvMapview(@RequestBody RapdrpLocationModel model) {
        return rapdrpService.getRapdrpPole33kvMapview(model);
    }

    @PostMapping("/getRapdrpConsumerMapview")
    public Object getRapdrpConsumerMapview(@RequestBody RapdrpLocationModel model) {
        return rapdrpService.getRapdrpConsumerMapview(model);
    }

    @GetMapping("/getsscapacityptrlist/{code_of_feeder}")
    public List<DashboardSummary_33kvModel> getSS_CapacityPTRList(@PathVariable String code_of_feeder) {
        return rapdrpService.getSS_CapacityPTRList(code_of_feeder);
    }


    @GetMapping("/hierarchy")
    public LocationMaster gethierarchy(@RequestParam String loginCode) {
        final String methodName = "gethirarchy()";
        logger.info("{} called for the Location code : {}", methodName, loginCode);

        if (loginCode == null || loginCode.trim().isEmpty()) {
            throw new InvalidInputException("Location code can not be null or empty");
        }

        System.out.println("login code" + loginCode);

        LocationMaster data = rapdrpService.getLocationMaster(loginCode);

        if (data == null) {
            throw new ResourceNotFoundException("Location data not found for code =" + loginCode);
        }
        return data;
    }


    @GetMapping("/dtrList")
    public List<Map<String, Object>> getDtrList(@RequestParam String feeder_code) {
        final String methodName = "getDtrList()";
        logger.info("{} called for feeder code : {}", methodName, feeder_code);

        if (feeder_code == null || feeder_code.isEmpty()) {
            throw new InvalidInputException("Feeder code can not be null or empty");
        }

        List<Map<String, Object>> dtrList = rapdrpService.getDtrList(feeder_code);
        System.out.println("DTR list size = " + dtrList.size());

        if (dtrList == null || dtrList.isEmpty()) {
            throw new ResourceNotFoundException("Dtr list not found for feeder_code=" + feeder_code);
        }
        return dtrList;
    }

    @GetMapping("/dtrmapview")
    public List<Map<String, Object>> getDtrMapView(@RequestParam String dtr_unique_code) {
        String methodName = "getDtrMapView()";
        logger.info("{} called for the parameter {}", methodName, dtr_unique_code);

        if (dtr_unique_code == null || dtr_unique_code.isEmpty()) {
            throw new InvalidInputException("DTR code can not be null or empty");
        }

        List<Map<String, Object>> dtrMapView = rapdrpService.getDtrMapView(dtr_unique_code);
        System.out.println("size of dtr map view data =" + dtrMapView.size());

        if (dtrMapView == null || dtrMapView.isEmpty()) {
            throw new ResourceNotFoundException("No DtrList found for the dtr_unique_code :" + dtr_unique_code);
        }
        return dtrMapView;
    }

    @PostMapping("/getltkvlinemapview")
    public Object getLTkvLineMapview(@RequestBody RapdrpLocationModel model) {
        final String methodName = "getltkvlinemapview()";
        logger.info("{} called for feeder code: {} and lt_feeder_code: {}", methodName, model.getCode_of_feeder(), model.getLt_feeder_code());
        if (model.getCode_of_feeder() == null || model.getCode_of_feeder().isEmpty() || model.getLt_feeder_code() == null || model.getLt_feeder_code().isEmpty()) {
            throw new InvalidInputException("Feeder code or lt_feeder code can not be blank/empty");
        }
        return rapdrpService.getLTkvLineMapview(model);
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


    @PostMapping("/feederlistpaging")
    public List<FeederList> getFeederListByPaging(@RequestBody FeederList feederSearch) {
        return rapdrpRespository.getFeederListByPaging(feederSearch);
//    rapdrpRespository.getFeederListByPaging(feederSearch)
    }

  @PostMapping("/getfeederdata")
  public Object GetFeederData(@RequestBody feederentryupdate feeder_data) {
    System.out.println(feeder_data.toString());
    return rapdrpRespository.GetFeederData(feeder_data);
  }

    @PostMapping("/user/usersearchlist")
    public List<UserBaseDetailsModel> getUserSearchList(@RequestBody UserBaseDetailsFilter filter) {
        return this.rapdrpRespository.getUserSearchList(filter);
    }

    @PostMapping("/getRapdrp11kvHTLineMapview")
    public Object getRapdrp11kvHTLineMapview(@RequestBody RapdrpLocationModel model) {
        return rapdrpRespository.getRapdrp11kvHTLineMapview(model);
    }


    //    for tripping (multiple feeders)
    @GetMapping("/tripping/getRapdrpDTRMapviewNew")
    public Object getRapdrpDTRMapView3(
            @RequestParam(required = false, defaultValue = "") String region,
            @RequestParam(required = false, defaultValue = "") String circle,
            @RequestParam(required = false, defaultValue = "") String division,
            @RequestParam(required = false, defaultValue = "") String dc,
            @RequestParam List<String> feederCodes) {
        final String methodName = "getRapdrpDTRMapView()";
        logger.info(methodName + " called for parameter :" + feederCodes.toString());
        System.out.println("Feeder List = "+feederCodes.toString());

        if (feederCodes.size() == 0) {
            throw new InvalidInputException("Feeders not provided");
        }

        RapdrpLocationModelNew modelNew = new RapdrpLocationModelNew();
        modelNew.setCode_of_feeder(feederCodes);
        Object data = rapdrpService.getRapdrpDTRMapview(modelNew);

        if (data == null) {
            throw new ResourceNotFoundException("No Mapview available for given parameters: " + feederCodes);
        }
        return data;
    }

    @GetMapping("/tripping/getRapdrpPole11kvMapviewNew")
    public Object getRapdrpPole11kvMapview3(
            @RequestParam(required = false, defaultValue = "") String region,
            @RequestParam(required = false, defaultValue = "") String circle,
            @RequestParam(required = false, defaultValue = "") String division,
            @RequestParam(required = false, defaultValue = "") String dc,
            @RequestParam List<String> feederCodes) {
        final String methodName = "getRapdrpPole11kvMapview3()";
        logger.info("{} called for feeders {}", methodName, feederCodes);

        if (feederCodes == null || feederCodes.isEmpty()) {
            throw new InvalidInputException("Feeder codes are required");
        }

        RapdrpLocationModelNew model = new RapdrpLocationModelNew();
        model.setCode_of_feeder(feederCodes);

        Object data = rapdrpService.getRapdrpPole11kvMapview(model);

        if (data == null) {
            throw new ResourceNotFoundException(
                    "No Mapview available for given feeders: " + feederCodes);
        }
        return data;
    }

    @GetMapping("/tripping/getRapdrp33kvSubstationMapviewNew")
    public Object getSubstation33KvssMapview(
            @RequestParam(required = false, defaultValue = "") String region,
            @RequestParam(required = false, defaultValue = "") String circle,
            @RequestParam(required = false, defaultValue = "") String division,
            @RequestParam(required = false, defaultValue = "") String dc,
            @RequestParam List<String> feederCodes) {

        final String methodName = "getSubstation33KvssMapview()";
        logger.info("{} called for feeders {}", methodName, feederCodes);

        if (feederCodes == null || feederCodes.isEmpty()) {
            throw new InvalidInputException("Feeder codes are required");
        }

        RapdrpLocationModelNew model = new RapdrpLocationModelNew();
        model.setCode_of_feeder(feederCodes);

        Object data = rapdrpService.getRapdrpSubstation33KvMapview(model);

        if (data == null) {
            throw new ResourceNotFoundException(
                    "No substation data found for feeders: " + feederCodes);
        }

        return data;
    }

    @GetMapping("tripping/getRapdrp11kvHTLineMapviewNew")
    public Object getRapdrp11kvHTLineMapviewNew(
            @RequestParam(required = false, defaultValue = "") String region,
            @RequestParam(required = false, defaultValue = "") String circle,
            @RequestParam(required = false, defaultValue = "") String division,
            @RequestParam(required = false, defaultValue = "") String dc,
            @RequestParam List<String> feederCodes) {

        RapdrpLocationModelNew model = new RapdrpLocationModelNew();

        model.setCode_of_region(region);
        model.setCode_of_circle(circle);
        model.setCode_of_division(division);
        model.setCode_of_distribution_center(dc);
        model.setCode_of_feeder(feederCodes);

        return rapdrpRespository.getRapdrp11kvHTLineMapview(model);
    }
}
