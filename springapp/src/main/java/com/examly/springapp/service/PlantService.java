package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Plant;
import com.examly.springapp.repository.PlantRepository;


@Service
public class PlantService {
    @Autowired
    PlantRepository plantRepository;
    
    public Plant addPlant(Plant plant){
        return plantRepository.save(plant);
    }

    public List<Plant> getAllPlants() {
        return  plantRepository.findAll();
    }

    public Optional<Plant> getPlantById(Long id){
        return plantRepository.findById(id);
    }

    public List<Plant> generateCarePlan(String method){
        if("water".equalsIgnoreCase(method)){
            return plantRepository.findAllByOrderByWateringFrequencyAsc();

        }
        else if("sunlight".equalsIgnoreCase(method)){
            return plantRepository.findAllByOrderBySunlightHoursDesc();
        }
        else{
            return plantRepository.findAll();
        }
    }

    public String updatePlant(Long id,Plant plant){
        if(plantRepository.existsById(id)){
            plantRepository.save(plant);
            return "Plants Updated Successfully";
        }
        else{
            return "Plants Not Updated Successfully";
        }
    }
    public void deletePlant(Long id){
            plantRepository.deleteById(id);    
           
    }

    public boolean existsById(Long id) {
        return plantRepository.existsById(id);
    }

    public Page<Plant> getPlants(String plantName,Pageable pageable){
        if(!plantName.isEmpty()){
            return plantRepository.findByPlantNameContainingIgnoreCase(plantName,pageable);

        }
        else{
            return plantRepository.findAll(pageable);
        }
    }
      
}
