package com.examly.springapp.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.Species;
import com.examly.springapp.repository.SpeciesRepository;

import java.util.List;
import java.util.Optional;

@Service
public class SpeciesService {

    @Autowired
    private SpeciesRepository speciesRepository;

    public Species addSpecies(Species species) {
        return speciesRepository.save(species);
    }

    public List<Species> getAllSpecies() {
        return speciesRepository.findAll();
    }

    public Optional<Species> getSpeciesById(Long id) {
        return speciesRepository.findById(id);
    }

    public void deleteSpecies(Long id) {
        speciesRepository.deleteById(id);
    }
}
