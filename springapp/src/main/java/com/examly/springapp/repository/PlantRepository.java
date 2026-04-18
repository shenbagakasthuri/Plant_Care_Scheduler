package com.examly.springapp.repository;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.examly.springapp.model.Plant;
@Repository

public interface PlantRepository extends JpaRepository<Plant,Long>{
    
    
    List<Plant> findAllByOrderByWateringFrequencyAsc();

    List<Plant> findAllByOrderBySunlightHoursDesc();

    Page<Plant> findByPlantNameContainingIgnoreCase(String plantName, Pageable pageable);
}

    
