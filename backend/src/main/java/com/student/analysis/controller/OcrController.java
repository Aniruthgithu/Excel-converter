package com.student.analysis.controller;

import com.student.analysis.dto.OcrResponseDto;
import com.student.analysis.service.OcrService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Slf4j
public class OcrController {

    private final OcrService ocrService;

    @Value("${app.upload-dir}")
    private String uploadDir;

    @PostMapping("/image/upload")
    public ResponseEntity<?> uploadImage(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Please select an image."));
        }

        String originalFilename = StringUtils.cleanPath(file.getOriginalFilename());
        String extension = "";
        if (originalFilename.contains(".")) {
            extension = originalFilename.substring(originalFilename.lastIndexOf(".")).toLowerCase();
        }
        
        if (!extension.equals(".jpg") && !extension.equals(".jpeg") && !extension.equals(".png") && !extension.equals(".webp")) {
            return ResponseEntity.badRequest().body(Map.of("error", "Invalid image format. Only JPG, JPEG, PNG, WEBP are allowed."));
        }

        try {
            File uploadDirectory = new File(uploadDir);
            if (!uploadDirectory.exists()) {
                uploadDirectory.mkdirs();
            }

            String newFilename = UUID.randomUUID().toString() + extension;
            Path targetLocation = Paths.get(uploadDir).resolve(newFilename);
            Files.copy(file.getInputStream(), targetLocation, StandardCopyOption.REPLACE_EXISTING);

            String fileUrl = "/uploads/" + newFilename;
            
            log.info("Incoming upload: {}", originalFilename);
            log.info("OCR started");
            long startTime = System.currentTimeMillis();

            OcrResponseDto result = ocrService.processImage(fileUrl);

            long endTime = System.currentTimeMillis();
            log.info("OCR finished");
            log.info("Processing time: {} ms", (endTime - startTime));
            
            // Return JSON structure requested
            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "OCR completed");
            response.put("studentData", result.getStudentData());
            response.put("rawText", "Extracted text via OCR");
            
            double conf = 0.0;
            if (result.getConfidenceScores() != null && !result.getConfidenceScores().isEmpty()) {
                conf = result.getConfidenceScores().values().stream().mapToInt(Integer::intValue).average().orElse(0.0);
            }
            response.put("confidence", conf);
            log.info("Confidence: {}%", conf);
            
            // Keep the image so frontend can display it in Verify and Details pages
            // Files.deleteIfExists(targetLocation);

            return ResponseEntity.ok(response);
        } catch (Exception ex) {
            log.error("OCR Processing failed.", ex);
            return ResponseEntity.badRequest().body(Map.of("error", "OCR failed: " + ex.getMessage()));
        }
    }
}
