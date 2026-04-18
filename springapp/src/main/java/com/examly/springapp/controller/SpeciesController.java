package com.examly.springapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.Species;
import com.examly.springapp.service.SpeciesService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/species")
public class SpeciesController {

    @Autowired
    private SpeciesService speciesService;

    @PostMapping
    public Species addSpecies(@RequestBody Species species) {
        return speciesService.addSpecies(species);
    }

    @GetMapping
    public List<Species> getAllSpecies() {
        return speciesService.getAllSpecies();
    }

    @GetMapping("/{id}")
    public Optional<Species> getSpeciesById(@PathVariable Long id) {
        return speciesService.getSpeciesById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteSpecies(@PathVariable Long id) {
        speciesService.deleteSpecies(id);
    }
}
