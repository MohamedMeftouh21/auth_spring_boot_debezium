package com.example.auth_spring_boot_debezium.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.auth_spring_boot_debezium.model.File;

@Repository
public interface FileRepository extends JpaRepository<File, Long> {

}
