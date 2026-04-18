package com.examly.springapp.controller;

import com.examly.springapp.model.CarePlan;
import com.examly.springapp.service.CarePlanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/care-plans")
public class CarePlanController {

    @Autowired
    private CarePlanService carePlanService;

    @PostMapping
    public CarePlan addCarePlan(@RequestBody CarePlan carePlan) {
        return carePlanService.addCarePlan(carePlan);
    }

    @GetMapping
    public List<CarePlan> getAllCarePlans() {
        return carePlanService.getAllCarePlans();
    }

    @GetMapping("/{id}")
    public Optional<CarePlan> getCarePlanById(@PathVariable Long id) {
        return carePlanService.getCarePlanById(id);
    }

    @GetMapping("/plant/{plantId}")
    public List<CarePlan> getByPlant(@PathVariable Long plantId) {
        return carePlanService.getByPlant(plantId);
    }

    @GetMapping("/specialist/{specialistId}")
    public List<CarePlan> getBySpecialist(@PathVariable Long specialistId) {
        return carePlanService.getBySpecialist(specialistId);
    }

    @DeleteMapping("/{id}")
    public void deleteCarePlan(@PathVariable Long id) {
        carePlanService.deleteCarePlan(id);
    }
}
