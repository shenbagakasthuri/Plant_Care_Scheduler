package com.examly.springapp.model;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name="plants")
public class Plant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String plantName;
    private int wateringFrequency;
    private int sunlightHours;
    private int fertilizingFrequency;

    // Relationships
    @ManyToOne
    @JoinColumn(name = "owner_id")
    private User owner;

    @ManyToOne
    @JoinColumn(name = "species_id")
    private Species species;

    private String nickname;
    private String location;
    private LocalDate acquisitionDate;

    private Double currentHeightCm;
    private Double currentWidthCm;
    private String potSize;
    private String soilType;

    private LocalDateTime lastWateredDate;
    private LocalDateTime lastFertilizedDate;
    private LocalDateTime lastPrunedDate;
    private LocalDateTime lastRepottedDate;

    @Enumerated(EnumType.STRING)
    private HealthStatus healthStatus;

    @Column(columnDefinition = "TEXT")
    private String notes;

    private Boolean active = true;

    private LocalDateTime createdDate = LocalDateTime.now();
    private LocalDateTime updatedDate = LocalDateTime.now();

    // Enum for health status
    public enum HealthStatus {
        EXCELLENT, GOOD, FAIR, POOR, CRITICAL
    }

    // Constructors
    public Plant() {}

    public Plant(String plantName, int wateringFrequency, int sunlightHours, int fertilizingFrequency) {
        this.plantName = plantName;
        this.wateringFrequency = wateringFrequency;
        this.sunlightHours = sunlightHours;
        this.fertilizingFrequency = fertilizingFrequency;
       
    }

   // Getters & Setters
public Long getId() { return id; }
public void setId(Long id) { this.id = id; }

public String getPlantName() { return plantName; }
public void setPlantName(String plantName) { this.plantName = plantName; }

public int getWateringFrequency() { return wateringFrequency; }
public void setWateringFrequency(int wateringFrequency) { this.wateringFrequency = wateringFrequency; }

public int getSunlightHours() { return sunlightHours; }
public void setSunlightHours(int sunlightHours) { this.sunlightHours = sunlightHours; }

public int getFertilizingFrequency() { return fertilizingFrequency; }
public void setFertilizingFrequency(int fertilizingFrequency) { this.fertilizingFrequency = fertilizingFrequency; }

public User getOwner() { return owner; }
public void setOwner(User owner) { this.owner = owner; }

public Species getSpecies() { return species; }
public void setSpecies(Species species) { this.species = species; }

public String getNickname() { return nickname; }
public void setNickname(String nickname) { this.nickname = nickname; }

public String getLocation() { return location; }
public void setLocation(String location) { this.location = location; }

public LocalDate getAcquisitionDate() { return acquisitionDate; }
public void setAcquisitionDate(LocalDate acquisitionDate) { this.acquisitionDate = acquisitionDate; }

public Double getCurrentHeightCm() { return currentHeightCm; }
public void setCurrentHeightCm(Double currentHeightCm) { this.currentHeightCm = currentHeightCm; }

public Double getCurrentWidthCm() { return currentWidthCm; }
public void setCurrentWidthCm(Double currentWidthCm) { this.currentWidthCm = currentWidthCm; }

public String getPotSize() { return potSize; }
public void setPotSize(String potSize) { this.potSize = potSize; }

public String getSoilType() { return soilType; }
public void setSoilType(String soilType) { this.soilType = soilType; }

public LocalDateTime getLastWateredDate() { return lastWateredDate; }
public void setLastWateredDate(LocalDateTime lastWateredDate) { this.lastWateredDate = lastWateredDate; }

public LocalDateTime getLastFertilizedDate() { return lastFertilizedDate; }
public void setLastFertilizedDate(LocalDateTime lastFertilizedDate) { this.lastFertilizedDate = lastFertilizedDate; }

public LocalDateTime getLastPrunedDate() { return lastPrunedDate; }
public void setLastPrunedDate(LocalDateTime lastPrunedDate) { this.lastPrunedDate = lastPrunedDate; }

public LocalDateTime getLastRepottedDate() { return lastRepottedDate; }
public void setLastRepottedDate(LocalDateTime lastRepottedDate) { this.lastRepottedDate = lastRepottedDate; }

public HealthStatus getHealthStatus() { return healthStatus; }
public void setHealthStatus(HealthStatus healthStatus) { this.healthStatus = healthStatus; }

public String getNotes() { return notes; }
public void setNotes(String notes) { this.notes = notes; }

public Boolean getActive() { return active; }
public void setActive(Boolean active) { this.active = active; }

public LocalDateTime getCreatedDate() { return createdDate; }
public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }

public LocalDateTime getUpdatedDate() { return updatedDate; }
public void setUpdatedDate(LocalDateTime updatedDate) { this.updatedDate = updatedDate; }
}