package com.examly.springapp.controller;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Plant;
import com.examly.springapp.service.PlantService;


@RestController
@RequestMapping("/api/plants")
@CrossOrigin(origins="https://8081-eaadfbcbbfbdfdbfcdecfafccfe.premiumproject.examly.io")
public class PlantController {
    @Autowired
    PlantService plantService;
    
    @PostMapping()
    public Plant addPlant(@RequestBody Plant plant){
        return plantService.addPlant(plant);
    }
    @GetMapping()
    public List<Plant> getAllPlants(){
        return plantService.getAllPlants();
    }

    @GetMapping("/{id}")
    public Optional<Plant> getPlantById(@PathVariable Long id){
        return plantService.getPlantById(id);
    }

    @GetMapping("/plan")
    public List<Plant> generateCarePlan(@RequestParam(required = false) String method){
        return plantService.generateCarePlan(method);
    }

    @PutMapping("/{id}")
    public String updatePlant(@PathVariable Long id,@RequestBody Plant plant){
        return plantService.updatePlant(id,plant);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePlant(@PathVariable Long id){
        Optional<Plant> plant=plantService.getPlantById(id);
        
        if(plant.isPresent()){
            plantService.deletePlant(id);
            return ResponseEntity.noContent().build();
        }
        else{
            return ResponseEntity.notFound().build();
        }
    } 
    @GetMapping("/paginated")
    public Page<Plant> getPlantsPaginated(
                        @RequestParam(defaultValue = "") String plantName,
                        @RequestParam(defaultValue = "0") int page,
                        @RequestParam(defaultValue = "5") int size,
                        @RequestParam(defaultValue = "id") String sortBy,
                        @RequestParam(defaultValue = "asc") String sortDir

                    ) {
                        Sort sort=sortDir.equalsIgnoreCase("asc")? Sort.by(sortBy).ascending(): Sort.by(sortBy).descending();
                        Pageable pageable=PageRequest.of(page, size, sort);
                        return plantService.getPlants(plantName,pageable);
                        
                    }



}
