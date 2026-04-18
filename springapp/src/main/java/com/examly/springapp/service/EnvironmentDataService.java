package com.examly.springapp.service;

import com.examly.springapp.model.EnvironmentData;
import com.examly.springapp.repository.EnvironmentDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EnvironmentDataService {

    @Autowired
    private EnvironmentDataRepository environmentDataRepository;

    public EnvironmentData addEnvironmentData(EnvironmentData data) {
        return environmentDataRepository.save(data);
    }

    public List<EnvironmentData> getAllEnvironmentData() {
        return environmentDataRepository.findAll();
    }

    public Optional<EnvironmentData> getEnvironmentDataById(Long id) {
        return environmentDataRepository.findById(id);
    }

    public List<EnvironmentData> getEnvironmentDataByPlant(Long plantId) {
        return environmentDataRepository.findByPlantId(plantId);
    }

    public void deleteEnvironmentData(Long id) {
        environmentDataRepository.deleteById(id);
    }
}
