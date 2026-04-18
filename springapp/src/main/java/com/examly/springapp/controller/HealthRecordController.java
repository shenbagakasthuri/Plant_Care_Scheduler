package com.examly.springapp.controller;

import com.examly.springapp.model.HealthRecord;
import com.examly.springapp.service.HealthRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/health-records")
public class HealthRecordController {

    @Autowired
    private HealthRecordService healthRecordService;

    @PostMapping
    public HealthRecord addHealthRecord(@RequestBody HealthRecord record) {
        return healthRecordService.addHealthRecord(record);
    }

    @GetMapping
    public List<HealthRecord> getAllHealthRecords() {
        return healthRecordService.getAllHealthRecords();
    }

    @GetMapping("/{id}")
    public Optional<HealthRecord> getHealthRecordById(@PathVariable Long id) {
        return healthRecordService.getHealthRecordById(id);
    }

    @GetMapping("/plant/{plantId}")
    public List<HealthRecord> getHealthRecordsByPlant(@PathVariable Long plantId) {
        return healthRecordService.getHealthRecordsByPlant(plantId);
    }

    @DeleteMapping("/{id}")
    public void deleteHealthRecord(@PathVariable Long id) {
        healthRecordService.deleteHealthRecord(id);
    }
}
