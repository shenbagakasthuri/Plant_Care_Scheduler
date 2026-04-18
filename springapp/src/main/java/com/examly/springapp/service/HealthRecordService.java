package com.examly.springapp.service;

import com.examly.springapp.model.HealthRecord;
import com.examly.springapp.model.Plant;
import com.examly.springapp.repository.HealthRecordRepository;
import com.examly.springapp.repository.PlantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HealthRecordService {

    @Autowired
    private HealthRecordRepository healthRecordRepository;

    @Autowired
    private PlantRepository plantRepository;

    // Save HealthRecord safely
    public HealthRecord addHealthRecord(HealthRecord record) {
        if (record.getPlant() != null && record.getPlant().getId() != null) {
            Plant existingPlant = plantRepository.findById(record.getPlant().getId())
                    .orElseThrow(() -> new RuntimeException("Plant not found with id " + record.getPlant().getId()));
            record.setPlant(existingPlant);
        } else {
            throw new RuntimeException("Plant must be provided with a valid ID");
        }
        return healthRecordRepository.save(record);
    }

    public List<HealthRecord> getAllHealthRecords() {
        return healthRecordRepository.findAll();
    }

    public Optional<HealthRecord> getHealthRecordById(Long id) {
        return healthRecordRepository.findById(id);
    }

    public List<HealthRecord> getHealthRecordsByPlant(Long plantId) {
        return healthRecordRepository.findByPlantId(plantId);
    }

    public void deleteHealthRecord(Long id) {
        healthRecordRepository.deleteById(id);
    }
}
