package com.anilscript.GetAPIwz.controller;

import com.anilscript.GetAPIwz.dto.CivilWorkOfficeDTO;
import com.anilscript.GetAPIwz.model.CivilWorkModel;
import com.anilscript.GetAPIwz.service.CivilWorkService;

import jakarta.annotation.security.PermitAll;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/civilworks")
@CrossOrigin(origins = "*")
@PermitAll
public class CivilWorkController {

    private final CivilWorkService civilWorkService;

    @Value("${app.upload.dir}")
    private String uploadDir;

    public CivilWorkController(CivilWorkService civilWorkService) {
        this.civilWorkService = civilWorkService;
    }
//
//    // ✅ Create new civil work with office foreign key
//    @PostMapping("/create/{officeGeoId}")
//    public CivilWorkModel createCivilWork(@PathVariable Long officeGeoId, @RequestBody CivilWorkModel civilWork) {
//        civilWork.setTaskImagePath(basePath.toString()+civilWork.getTaskImagePath());
//        System.out.println(civilWork.getTaskImagePath());
//        return civilWorkService.createCivilWork(civilWork, officeGeoId);
//    }




    // ✅ Get all civil works
    @GetMapping("/all")
    public List<CivilWorkModel> getAllCivilWorks() {
        return civilWorkService.getAllCivilWorks();
    }

    // ✅ Get all civil works by specific office
    @GetMapping("/office/{officeGeoId}")
    public List<CivilWorkModel> getCivilWorksByOffice(@PathVariable Long officeGeoId) {
        return civilWorkService.getCivilWorksByOffice(officeGeoId);
    }

    // ✅ Update / Edit existing civil work
    @PutMapping("/update/{id}")
    public CivilWorkModel updateCivilWork(
            @PathVariable Long id,
            @RequestParam(required = false) Long officeGeoId,
            @RequestBody CivilWorkModel updatedCivilWork) {
        return civilWorkService.updateCivilWork(id, updatedCivilWork, officeGeoId);
    }

    //Basic INNER JOIN
    //
    //-- Get only civil works that have a linked office.
    //-- Result: Only records that exist in both tables (civil work + its corresponding office).
//    @GetMapping("/with-office")
//    public List<CivilWorkOfficeDTO> getCivilWorkWithOffice() {
//        return civilWorkService.getCivilWorkWithOffice();
//    }

//    @GetMapping("/with-offices/{circleCode}")
//    public List<CivilWorkOfficeDTO> getCivilWorkWithOffice(@PathVariable String circleCode) {
//        return civilWorkService.getCivilWorkWithOffice(circleCode);
//    }

//    working
//    @PostMapping("/create/{officeGeoId}")
//    public ResponseEntity<CivilWorkModel> createCivilWork(
//            @PathVariable Long officeGeoId,
//            @RequestParam("workType") String workType,
//            @RequestParam("workName") String workName,
//            @RequestParam("estimateNumber") String estimateNumber,
//            @RequestParam("completionDate") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate completionDate,
//            @RequestParam("file") MultipartFile file) throws IOException {
//
//        // ✅ Step 1: Ensure upload directory exists
//        File directory = new File(uploadDir);
//        if (!directory.exists() && !directory.mkdirs()) {
//            throw new IOException("Failed to create upload directory: " + uploadDir);
//        }
//
//        // ✅ Step 2: Generate unique file name to avoid conflicts
//        String filename = System.currentTimeMillis() + "_" + file.getOriginalFilename();
//        String filePath = uploadDir + filename;
//
//        // ✅ Step 3: Save file to disk
//        file.transferTo(new File(filePath));
//
//        // ✅ Step 4: Save database record
//        CivilWorkModel civilWork = new CivilWorkModel();
//        civilWork.setWorkType(workType);
//        civilWork.setWorkName(workName);
//        civilWork.setEstimateNumber(estimateNumber);
//        civilWork.setCompletionDate(completionDate);
//        civilWork.setTaskImagePath(filePath); // full path stored in DB
//
//        CivilWorkModel saved = civilWorkService.createCivilWork(civilWork, officeGeoId);
//
//        return ResponseEntity.ok(saved);
//    }

    @PostMapping("/create/{officeGeoId}")
    public ResponseEntity<CivilWorkModel> createCivilWork(
            @PathVariable Long officeGeoId,
            @RequestParam("workType") String workType,
            @RequestParam("workName") String workName,
            @RequestParam("estimateNumber") String estimateNumber,
            @RequestParam("completionDate")
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate completionDate,
            @RequestParam("file") MultipartFile file) throws IOException {

        // ✅ Create upload directory if not exists
        Path uploadPath = Paths.get(uploadDir);

        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        // ✅ Generate unique file name
        String filename = System.currentTimeMillis()
                + "_" + file.getOriginalFilename();

        // ✅ Full file path
        Path filePath = uploadPath.resolve(filename);

        // ✅ Save file
        Files.copy(file.getInputStream(), filePath,
                StandardCopyOption.REPLACE_EXISTING);

        // ✅ Save only filename in DB
        CivilWorkModel civilWork = new CivilWorkModel();

        civilWork.setWorkType(workType);
        civilWork.setWorkName(workName);
        civilWork.setEstimateNumber(estimateNumber);
        civilWork.setCompletionDate(completionDate);

        // Store relative path or filename only
        civilWork.setTaskImagePath(filename);

        CivilWorkModel saved =
                civilWorkService.createCivilWork(civilWork, officeGeoId);

        return ResponseEntity.ok(saved);
    }

    @GetMapping("/image/{filename:.+}")
    public ResponseEntity<Resource> getImage(
            @PathVariable String filename) {

        try {

            // ✅ Build file path
            Path filePath = Paths.get(uploadDir)
                    .resolve(filename)
                    .normalize();
            System.out.println("filePath = "+filePath);

            // ✅ Load resource
            Resource resource = new UrlResource(filePath.toUri());

            // ✅ Check file exists
            if (!resource.exists() || !resource.isReadable()) {
                return ResponseEntity.notFound().build();
            }

            // ✅ Detect content type dynamically
            String contentType = Files.probeContentType(filePath);

            if (contentType == null) {
                contentType = "application/octet-stream";
            }

            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(contentType))
                    .body(resource);

        } catch (Exception e) {

            throw new RuntimeException("Error while reading image: "
                    + e.getMessage());
        }
    }

    // ✅ Existing create endpoint here…

    // ✅ Search by circleCode
    @GetMapping("/byCircle/{circleCode}")
    public ResponseEntity<List<CivilWorkOfficeDTO>> getByCircle(@PathVariable String circleCode) {
        List<CivilWorkOfficeDTO> works = civilWorkService.getCivilWorkByCircleCode(circleCode);

        // convert full path to relative URL for each record
        for (CivilWorkOfficeDTO dto : works) {
            if (dto.getTaskImagePath() != null) {
                String filename = new File(dto.getTaskImagePath()).getName();
//                dto.setTaskImagePath("/gis/uploads/" + filename);
                dto.setTaskImagePath("/civilworks/image/" + filename);
///gis/uploads/
            }
        }

        return works.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(works);
    }

    @GetMapping("/alltasks")
    public ResponseEntity<List<CivilWorkOfficeDTO>> getAllTask() {
        List<CivilWorkOfficeDTO> works = civilWorkService.getCivilWorkTasks();

        // convert full path to relative URL for each record
        for (CivilWorkOfficeDTO dto : works) {
            if (dto.getTaskImagePath() != null) {
                String filename = new File(dto.getTaskImagePath()).getName();
//                dto.setTaskImagePath("/gis/uploads/" + filename);
                dto.setTaskImagePath("/civilworks/image/" + filename);

            }
        }

        return works.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(works);
    }

    // ✅ Retrieve stored image
//    @GetMapping("/image/{filename}")
//    public ResponseEntity<Resource> getImage(@PathVariable String filename) throws IOException {
//        Path imagePath = Paths.get(uploadDir).resolve(filename);
//        Resource resource = new UrlResource(imagePath.toUri());
//
//        if (!resource.exists()) {
//            return ResponseEntity.notFound().build();
//        }
//
//        String contentType = Files.probeContentType(imagePath);
//        if (contentType == null) {
//            contentType = "application/octet-stream";
//        }
//
//        return ResponseEntity.ok()
//                .contentType(MediaType.parseMediaType(contentType)).body(resource);
//    }


//    Working
//    @GetMapping("/image/{filename:.+}")
//    public ResponseEntity<Resource> getImage(@PathVariable String filename) {
//        try {
//            Path path = Paths.get(uploadDir).resolve(filename).normalize();
//            Resource resource = new UrlResource(path.toUri());
//
//            if (resource.exists()) {
//                String contentType = Files.probeContentType(path);
//                if (contentType == null) contentType = "application/octet-stream";
//
//                return ResponseEntity.ok()
//                        .contentType(MediaType.parseMediaType(contentType))
//                        .header(HttpHeaders.ACCESS_CONTROL_ALLOW_ORIGIN, "*") // optional extra safety
//                        .body(resource);
//            } else {
//                return ResponseEntity.notFound().build();
//            }
//
//        } catch (Exception e) {
//            e.printStackTrace();
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
//        }
//    }
}