package com.anilscript.GetAPIwz.controller;

import com.anilscript.GetAPIwz.model.*;
import com.anilscript.GetAPIwz.repository.SurveyDataSyncRepository;
import com.fasterxml.jackson.core.JsonProcessingException;
import org.json.JSONException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.text.ParseException;
import java.util.List;

@RestController
public class FeederSurveyController {
  public static final String BASE_URL = "/api/v2/feeder";
  @Autowired
  private SurveyDataSyncRepository surveyDataSyncRepository;

  @GetMapping("/mobile/appversion")
  public AppVersion getAppVersion() {
    return this.surveyDataSyncRepository.getAppVersion();
  }

  @GetMapping("/mobile/getfeederlist/{userid}")
  public List<RapdrpFeederMaster> getFeederList(@PathVariable String userid) {
    return this.surveyDataSyncRepository.getFeederList(userid);
  }

  @GetMapping("/mobile/getfeederdata/{feeder_code}/{userid}/{feeder_type}")
  public FeederDataList getFeederData(@PathVariable String feeder_code, @PathVariable String userid, @PathVariable String feeder_type) {
    return this.surveyDataSyncRepository.getFeederData(feeder_code, userid, feeder_type);
  }

  @PostMapping("/mobile/syncfeederdata")
  public boolean syncFeederData(@RequestBody SyncFeederData data) throws SQLException {
    return this.surveyDataSyncRepository.syncFeederData(data.feeder_data);
  }

  @GetMapping("/mobile/completefeedersurvey/{feeder_code}/{userid}")
  public boolean completeFeederSurvey(@PathVariable String feeder_code, @PathVariable String userid) throws SQLException {
    return surveyDataSyncRepository.completeFeederSurvey(feeder_code, userid);
  }

  @PostMapping("/mobile/getlayereditdbpreset")
  public LayerDBPresetVersion GetLayerEditDBPreset(@RequestBody TableStructureUpdated structure_updated_on) throws SQLException {
    return surveyDataSyncRepository.GetLayerEditDBPreset(structure_updated_on.getTable_structure_updated_on());
  }

  @GetMapping("/mobile/gettablequery")
  public List<String> GetTableQuery() throws SQLException {
    return surveyDataSyncRepository.GetTableQuery();
  }

  @PostMapping("/mobile/getjobslayerdata")
  public MobileJobMasterList GetJobsLayerData(@RequestBody MobileJobMasterList jobLayer) throws SQLException, JsonProcessingException {
    return surveyDataSyncRepository.GetJobsLayerData(jobLayer);
  }

  @PostMapping("/mobile/savejobslayerdata")
  public boolean SaveJobLayerData(@RequestBody JsonLayerData layerData) throws SQLException, JsonProcessingException, JSONException, ParseException {
    return surveyDataSyncRepository.SaveJobLayerData(layerData);
  }

  @GetMapping("/mobile/getassignedjobs/{userid}")
  public List<MobileJobMasterList> GetAssignedJobs(@PathVariable String userid) throws SQLException, JsonProcessingException {
    return surveyDataSyncRepository.GetAssignedJobs(userid);
  }

  @GetMapping("/mobile/jobdetailsbyid/{jobid}")
  public MobileJobMasterList GetJobdetailsById(@PathVariable Integer jobid) throws SQLException, JsonProcessingException {
    return surveyDataSyncRepository.GetJobdetailsById(jobid);
  }
  @PostMapping("/mobile/gettaskwisejoblayerdata")
  public MobileJobMasterList GetTaskwiseJobsLayerData(@RequestBody MobileJobMasterList jobLayer) throws SQLException, JsonProcessingException {
    return surveyDataSyncRepository.GetTaskwiseJobsLayerData(jobLayer);
  }
  @PostMapping("/mobile/getjobslayerdataweb")
  public MobileJobMasterList GetJobsLayerDataWeb(@RequestBody MobileJobMasterList jobLayer) throws SQLException, JsonProcessingException {
    return surveyDataSyncRepository.GetJobsLayerDataWeb(jobLayer);
  }
  @PostMapping("/mobile/savejobslayerdataweb")
  public boolean SaveJobLayerDataWeb(@RequestBody JsonLayerData layerData) throws SQLException, JsonProcessingException, JSONException {
    return surveyDataSyncRepository.SaveJobLayerDataWeb(layerData);
  }
  @GetMapping("/mobile/isjobdownloaded/{jobid}")
  public boolean IsJobDownloaded(@PathVariable Integer jobid) throws SQLException, JsonProcessingException {
    return surveyDataSyncRepository.IsJobDownloaded(jobid);
  }
  @PostMapping("/mobile/jobattributesmaster")
  public List<jobattributemodel> JobAttributesMaster() throws SQLException {
    return surveyDataSyncRepository.JobAttributesMaster();
  }
}
