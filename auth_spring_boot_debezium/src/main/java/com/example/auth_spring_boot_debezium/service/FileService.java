package com.example.auth_spring_boot_debezium.service;

import com.example.auth_spring_boot_debezium.model.File;
import com.example.auth_spring_boot_debezium.repository.FileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FileService {

    @Autowired
    private FileRepository fileRepository;


    public File save(File file) {
        return fileRepository.save(file);
    }

    public List<File> findByTitle(String title) {

        return fileRepository.findAll();
    }

    public File findById(Long id) {
        return fileRepository.findById(id).orElse(null);
    }

  
}
