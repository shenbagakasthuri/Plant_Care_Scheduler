package com.examly.springapp.controller;

import com.examly.springapp.model.EnvironmentData;
import com.examly.springapp.service.EnvironmentDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/environment")
public class EnvironmentDataController {

    @Autowired
    private EnvironmentDataService environmentDataService;

    @PostMapping
    public EnvironmentData addEnvironmentData(@RequestBody EnvironmentData data) {
        return environmentDataService.addEnvironmentData(data);
    }

    @GetMapping
    public List<EnvironmentData> getAllEnvironmentData() {
        return environmentDataService.getAllEnvironmentData();
    }

    @GetMapping("/{id}")
    public Optional<EnvironmentData> getEnvironmentDataById(@PathVariable Long id) {
        return environmentDataService.getEnvironmentDataById(id);
    }

    @GetMapping("/plant/{plantId}")
    public List<EnvironmentData> getEnvironmentDataByPlant(@PathVariable Long plantId) {
        return environmentDataService.getEnvironmentDataByPlant(plantId);
    }

    @DeleteMapping("/{id}")
    public void deleteEnvironmentData(@PathVariable Long id) {
        environmentDataService.deleteEnvironmentData(id);
    }
}
