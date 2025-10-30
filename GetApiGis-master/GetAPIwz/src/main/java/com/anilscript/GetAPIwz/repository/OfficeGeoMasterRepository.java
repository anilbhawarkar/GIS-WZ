package com.anilscript.GetAPIwz.repository;

import com.anilscript.GetAPIwz.model.OfficeGeoMaster;
import com.anilscript.GetAPIwz.model.WorkDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OfficeGeoMasterRepository extends JpaRepository<OfficeGeoMaster, Long> {

    @Query("SELECT ogm FROM OfficeGeoMaster ogm WHERE ogm.circleCode = :circleCode")
    List<OfficeGeoMaster> findAllByCircleCode(@Param("circleCode") String circleCode);

//    List<OfficeGeoMaster> findByCircleCode(String circleCode);
//    List<OfficeGeoMaster> findByCircle(String circle);
}


//@Query(value = "SELECT * FROM public.work_details w WHERE w.work_status = ''", nativeQuery = true)
//List<WorkDetails> findByWorkStatus();