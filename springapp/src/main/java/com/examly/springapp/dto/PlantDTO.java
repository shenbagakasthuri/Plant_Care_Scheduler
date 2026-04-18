package com.examly.springapp.dto;

import com.examly.springapp.model.Plant.HealthStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlantDTO {

    private Long id;                     // Frontend & Backend
    private String name;                 // Maps to Plant.plantName
    private String wateringFrequency;    // Frontend-friendly format
    private int sunlightHours;           // Backend
    private int fertilizingFrequency;    // Backend
    private LocalDateTime lastWateredDate; // Frontend display

    // Optional SRS fields
    private String nickname;
    private String location;
    private LocalDate acquisitionDate;
    private Double currentHeightCm;
    private Double currentWidthCm;
    private String potSize;
    private String soilType;
    private LocalDateTime lastFertilizedDate;
    private LocalDateTime lastPrunedDate;
    private LocalDateTime lastRepottedDate;
    private HealthStatus healthStatus;
    private String notes;
    private Boolean active;
}
