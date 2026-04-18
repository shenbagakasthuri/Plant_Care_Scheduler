package com.examly.springapp.repository;

import com.examly.springapp.model.CarePlan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CarePlanRepository extends JpaRepository<CarePlan, Long> {
    List<CarePlan> findByPlantId(Long plantId);
    List<CarePlan> findBySpecialistId(Long specialistId);
}
