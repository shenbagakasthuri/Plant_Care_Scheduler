package com.examly.springapp.service;

import com.examly.springapp.model.CarePlan;
import com.examly.springapp.repository.CarePlanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CarePlanService {

    @Autowired
    private CarePlanRepository carePlanRepository;

    public CarePlan addCarePlan(CarePlan carePlan) {
        return carePlanRepository.save(carePlan);
    }

    public List<CarePlan> getAllCarePlans() {
        return carePlanRepository.findAll();
    }

    public Optional<CarePlan> getCarePlanById(Long id) {
        return carePlanRepository.findById(id);
    }

    public List<CarePlan> getByPlant(Long plantId) {
        return carePlanRepository.findByPlantId(plantId);
    }

    public List<CarePlan> getBySpecialist(Long specialistId) {
        return carePlanRepository.findBySpecialistId(specialistId);
    }

    public void deleteCarePlan(Long id) {
        carePlanRepository.deleteById(id);
    }
}
