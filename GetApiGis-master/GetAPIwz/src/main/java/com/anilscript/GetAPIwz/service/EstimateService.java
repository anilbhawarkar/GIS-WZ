package com.anilscript.GetAPIwz.service;

import com.anilscript.GetAPIwz.Interfaces.EstimateRepositoryInterface;
import com.anilscript.GetAPIwz.exception.InvalidInputException;
import com.anilscript.GetAPIwz.model.NewUpdateEstimateModel;
import com.anilscript.GetAPIwz.repository.EstimateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class EstimateService {

    @Autowired
    private EstimateRepositoryInterface estimateRepositoryInterface;

    @Autowired
    private JdbcTemplate jdbcTemplateObject;

    @Autowired
    private EstimateRepository estimateRepository;

    public String updateEstimate(NewUpdateEstimateModel model) {

//        checking for Pole or DTR
        if (model.getStructureType() == null || model.getStructureType().isBlank()) {
            String Sql = "select * from electric.distribution_transformer where pole_code = '" + model.getStructureCode() + "'";
            System.out.println(Sql);
            List<Map<String, Object>> data = jdbcTemplateObject.queryForList(Sql);
            System.out.println(data.size());
            if(data.size() == 0)
            {
                model.setStructureType("pole");
            }
            else
            {
                model.setStructureType("DTR");
            }
        }
//      preventing duplicate entries in substation
        System.out.println("preventing duplicate entries");
        String Sql = "select * from mpwz.estimate_details_list where structure_code = '"+model.getStructureCode()+"'";
        System.out.println(Sql);
        List<Map<String, Object>> data = jdbcTemplateObject.queryForList(Sql);
        System.out.println(data.size());
        if(data.size() != 0)
        {
            for (Map<String, Object> d : data)
            {
                System.out.println(d.get("estimateno"));
                String estimate = (String) d.get("estimateno");
                if(estimate.equals(model.getEstimateNo()))
                {
                    System.out.println("String is equeal");
                    throw new InvalidInputException("Estimate Number is already updated");
                }
            }
        }
//        saving data into the table
        estimateRepositoryInterface.save(model);
        return null;

    }

    public List<Map<String, Object>> getDataEstimate(String estimateno) {
        return estimateRepository.getDataEstimate(estimateno);
    }

    public List<Map<String, Object>> reportEstimateUpdatedCircle() {
        return estimateRepository.reportEstimateUpdatedCircle();
    }

  public List<Map<String, Object>> reportEstimateUpdatedDivision() {
    return estimateRepository.reportEstimateUpdatedDivision();
  }

    public List<Map<String, Object>> reportEstimateUpdatedList() {
        return estimateRepository.reportEstimateUpdatedList();
    }


//    public List<String> getEstimateNoList(String circleId) {
//        return estimateRepository.getEstimateNoList(circleId);
//    }
}
