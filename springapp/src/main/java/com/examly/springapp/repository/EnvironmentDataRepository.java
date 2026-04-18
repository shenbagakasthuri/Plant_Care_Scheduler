package com.examly.springapp.repository;

import com.examly.springapp.model.EnvironmentData;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EnvironmentDataRepository extends JpaRepository<EnvironmentData, Long> {
    List<EnvironmentData> findByPlantId(Long plantId);
}
