package com.examly.springapp.service;

import com.examly.springapp.model.Consultation;
import com.examly.springapp.repository.ConsultationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ConsultationService {

    @Autowired
    private ConsultationRepository consultationRepository;

    public Consultation addConsultation(Consultation consultation) {
        return consultationRepository.save(consultation);
    }

    public List<Consultation> getAllConsultations() {
        return consultationRepository.findAll();
    }

    public Optional<Consultation> getConsultationById(Long id) {
        return consultationRepository.findById(id);
    }

    public List<Consultation> getByOwner(Long ownerId) {
        return consultationRepository.findByOwnerId(ownerId);
    }

    public List<Consultation> getBySpecialist(Long specialistId) {
        return consultationRepository.findBySpecialistId(specialistId);
    }

    public List<Consultation> getByPlant(Long plantId) {
        return consultationRepository.findByPlantId(plantId);
    }

    public void deleteConsultation(Long id) {
        consultationRepository.deleteById(id);
    }
}
