package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.examly.springapp.model.Species;

public interface SpeciesRepository extends JpaRepository<Species, Long> {
    Species findByScientificName(String scientificName);
}
