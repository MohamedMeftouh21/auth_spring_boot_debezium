package com.example.auth_spring_boot_debezium.controller;


import com.example.auth_spring_boot_debezium.dto.ApiResponse;
import com.example.auth_spring_boot_debezium.model.File;
import com.example.auth_spring_boot_debezium.service.FileService;
import com.example.auth_spring_boot_debezium.service.S3Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;


@RestController
@RequestMapping("/api")
public class S3Controller {

    private static final Logger logger = LoggerFactory.getLogger(S3Controller.class);

    @Autowired
    private S3Service s3Service;

    @Autowired
    private FileService fileService;

    @Value("${aws.endpoint}") // MinIO/S3 host path from application.properties
    private String s3Host;

    @Value("${aws.s3.bucket}") // Bucket name from application.properties
    private String bucketName;

    @PostMapping("/file")
    public ResponseEntity<ApiResponse<File>>  createFileWithFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam("title") String title
    ) {
        try {
            File newFile = new File();
            newFile.setTitle(title);
            File savedFile = fileService.save(newFile);
            Long fileId = savedFile.getId();

            String key = String.valueOf(fileId);

            s3Service.uploadMultipartFile(file, key);

            String fileUrl = String.format("%s/%s/%s", s3Host, bucketName, key, file.getOriginalFilename());
            logger.info("File uploaded to S3/MinIO with URL: {}", fileUrl);

            savedFile.setUrl(fileUrl);
            fileService.save(savedFile);

            return ApiResponse.success(HttpStatus.CREATED, "File created successfully!", savedFile);

        } catch (Exception e) {
            logger.error("Error occurred while creating file: ", e);
            return ResponseEntity.status(500).build();
        }
    }

    
   
   

}