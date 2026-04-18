package com.examly.springapp.controller;

import com.examly.springapp.model.Consultation;
import com.examly.springapp.service.ConsultationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/consultations")
public class ConsultationController {

    @Autowired
    private ConsultationService consultationService;

    @PostMapping
    public Consultation addConsultation(@RequestBody Consultation consultation) {
        return consultationService.addConsultation(consultation);
    }

    @GetMapping
    public List<Consultation> getAllConsultations() {
        return consultationService.getAllConsultations();
    }

    @GetMapping("/{id}")
    public Optional<Consultation> getConsultationById(@PathVariable Long id) {
        return consultationService.getConsultationById(id);
    }

    @GetMapping("/owner/{ownerId}")
    public List<Consultation> getByOwner(@PathVariable Long ownerId) {
        return consultationService.getByOwner(ownerId);
    }

    @GetMapping("/specialist/{specialistId}")
    public List<Consultation> getBySpecialist(@PathVariable Long specialistId) {
        return consultationService.getBySpecialist(specialistId);
    }

    @GetMapping("/plant/{plantId}")
    public List<Consultation> getByPlant(@PathVariable Long plantId) {
        return consultationService.getByPlant(plantId);
    }

    @DeleteMapping("/{id}")
    public void deleteConsultation(@PathVariable Long id) {
        consultationService.deleteConsultation(id);
    }
}
