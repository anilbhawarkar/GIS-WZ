package com.anilscript.GetAPIwz.service;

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
    private EstimateRepository estimateRepository;

    @Autowired
    private JdbcTemplate jdbcTemplateObject;

    public String updateEstimate(NewUpdateEstimateModel model) {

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

        estimateRepository.save(model);
        return null;

    }
}
