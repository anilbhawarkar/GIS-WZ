package com.anilscript.GetAPIwz.repository;

import com.anilscript.GetAPIwz.dto.CivilWorkOfficeDTO;
import com.anilscript.GetAPIwz.model.CivilWorkModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CivilWorkRepository extends JpaRepository<CivilWorkModel, Long> {

//    @Query("""
//        SELECT new com.anilscript.GetAPIwz.dto.CivilWorkOfficeDTO(
//            cw.id, cw.workName, cw.workType, cw.estimateNumber, cw.completionDate
//            ogm.nameOfLocation, ogm.circle, ogm.division, ogm.region
//        )
//        FROM CivilWorkModel cw
//        INNER JOIN cw.officeGeoMaster ogm
//    """)
//    List<CivilWorkOfficeDTO> findCivilWorkWithOfficeDetails();
@Query("""
    SELECT new com.anilscript.GetAPIwz.dto.CivilWorkOfficeDTO(
        cw.id,
        cw.workName,
        cw.workType,
        cw.estimateNumber,
        cw.completionDate,
        cw.taskImagePath,
        ogm.nameOfLocation,
        ogm.circle,
        ogm.circleCode,
        ogm.division,
        ogm.region,
        ogm.lat,
        ogm.lng
    )
    FROM CivilWorkModel cw
    INNER JOIN cw.officeGeoMaster ogm
    WHERE ogm.circleCode = :circleCode
""")
List<CivilWorkOfficeDTO> findCivilWorkWithOfficeDetails(@Param("circleCode") String circleCode);

    @Query("""
    SELECT new com.anilscript.GetAPIwz.dto.CivilWorkOfficeDTO(
        cw.id,
        cw.workName,
        cw.workType,
        cw.estimateNumber,
        cw.completionDate,
        cw.taskImagePath,
        ogm.nameOfLocation,
        ogm.circle,
        ogm.circleCode,
        ogm.division,
        ogm.region,
        ogm.lat,
        ogm.lng
    )
    FROM CivilWorkModel cw
    INNER JOIN cw.officeGeoMaster ogm
""")
    Optional<Object> findAllTasts();

    @Query("""
    SELECT new com.anilscript.GetAPIwz.dto.CivilWorkOfficeDTO(
        cw.id,
        cw.workName,
        cw.workType,
        cw.estimateNumber,
        cw.completionDate,
        cw.taskImagePath,
        ogm.nameOfLocation,
        ogm.circle,
        ogm.circleCode,
        ogm.division,
        ogm.region,
        ogm.lat,
        ogm.lng
    )
    FROM CivilWorkModel cw
    INNER JOIN cw.officeGeoMaster ogm
""")
    List<CivilWorkOfficeDTO> findCivilWorkTasks();

}

//@Query("""
//        SELECT new com.anilscript.GetAPIwz.dto.CivilWorkOfficeDTO(
//            cw.id, cw.workName, cw.workType, cw.estimateNumber,
//            ogm.nameOfLocation, ogm.circle, ogm.division, ogm.region
//        )
//        FROM CivilWorkModel cw
//        INNER JOIN cw.officeGeoMaster ogm
//    """)
//List<CivilWorkOfficeDTO> findCivilWorkWithOfficeDetails();
//@Query("""
//        SELECT new com.anilscript.GetAPIwz.dto.CivilWorkOfficeDTO(
//            cw.id, cw.workName, cw.workType, cw.estimateNumber,
//            ogm.nameOfLocation, ogm.circle, ogm.division, ogm.region
//        )
//        FROM CivilWorkModel cw
//        INNER JOIN cw.officeGeoMaster ogm
//    """)
//List<CivilWorkOfficeDTO> findCivilWorkWithOfficeDetails(String circle);
//}