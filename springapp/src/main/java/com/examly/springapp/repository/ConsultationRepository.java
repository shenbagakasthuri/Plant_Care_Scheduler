package com.examly.springapp.repository;

import com.examly.springapp.model.Consultation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ConsultationRepository extends JpaRepository<Consultation, Long> {
    List<Consultation> findByOwnerId(Long ownerId);
    List<Consultation> findBySpecialistId(Long specialistId);
    List<Consultation> findByPlantId(Long plantId);
}
