package com.examly.springapp.model;

import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "species")
public class Species {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String commonName;
    @Column(unique = true, nullable = false)
    private String scientificName;

    private String familyName;

    @Enumerated(EnumType.STRING)
    private CareDifficulty careDifficulty;

    @Enumerated(EnumType.STRING)
    private LightRequirement lightRequirements;

    private Integer waterFrequencyDays;
    private Integer humidityMin;
    private Integer humidityMax;

    private Double temperatureMinCelsius;
    private Double temperatureMaxCelsius;

    private Double soilPhMin;
    private Double soilPhMax;

    @Enumerated(EnumType.STRING)
    private GrowthRate growthRate;

    private Integer maxHeightCm;
    private Integer fertilizerFrequencyDays;
    private Integer pruningFrequencyDays;
    private Integer repottingFrequencyMonths;

    @Column(columnDefinition = "TEXT")
    private String commonIssues; // can be stored as JSON string

    @Column(columnDefinition = "TEXT")
    private String careTips;

    private LocalDateTime createdDate = LocalDateTime.now();

    // Enums for constraints
    public enum CareDifficulty {
        EASY, MODERATE, DIFFICULT, EXPERT
    }

    public enum LightRequirement {
        LOW, MEDIUM, HIGH, DIRECT
    }

    public enum GrowthRate {
        SLOW, MODERATE, FAST
    }

    // Constructors
public Species() {}

public Species(String commonName, String scientificName, String familyName) {
this.commonName = commonName;
this.scientificName = scientificName;
this.familyName = familyName;
}

// Getters & Setters
public Long getId() { return id; }
public void setId(Long id) { this.id = id; }

public String getCommonName() { return commonName; }
public void setCommonName(String commonName) { this.commonName = commonName; }

public String getScientificName() { return scientificName; }
public void setScientificName(String scientificName) { this.scientificName = scientificName; }

public String getFamilyName() { return familyName; }
public void setFamilyName(String familyName) { this.familyName = familyName; }

public CareDifficulty getCareDifficulty() { return careDifficulty; }
public void setCareDifficulty(CareDifficulty careDifficulty) { this.careDifficulty = careDifficulty; }

public LightRequirement getLightRequirements() { return lightRequirements; }
public void setLightRequirements(LightRequirement lightRequirements) { this.lightRequirements = lightRequirements; }

public Integer getWaterFrequencyDays() { return waterFrequencyDays; }
public void setWaterFrequencyDays(Integer waterFrequencyDays) { this.waterFrequencyDays = waterFrequencyDays; }

public Integer getHumidityMin() { return humidityMin; }
public void setHumidityMin(Integer humidityMin) { this.humidityMin = humidityMin; }

public Integer getHumidityMax() { return humidityMax; }
public void setHumidityMax(Integer humidityMax) { this.humidityMax = humidityMax; }

public Double getTemperatureMinCelsius() { return temperatureMinCelsius; }
public void setTemperatureMinCelsius(Double temperatureMinCelsius) { this.temperatureMinCelsius = temperatureMinCelsius; }

public Double getTemperatureMaxCelsius() { return temperatureMaxCelsius; }
public void setTemperatureMaxCelsius(Double temperatureMaxCelsius) { this.temperatureMaxCelsius = temperatureMaxCelsius; }

public Double getSoilPhMin() { return soilPhMin; }
public void setSoilPhMin(Double soilPhMin) { this.soilPhMin = soilPhMin; }

public Double getSoilPhMax() { return soilPhMax; }
public void setSoilPhMax(Double soilPhMax) { this.soilPhMax = soilPhMax; }

public GrowthRate getGrowthRate() { return growthRate; }
public void setGrowthRate(GrowthRate growthRate) { this.growthRate = growthRate; }

public Integer getMaxHeightCm() { return maxHeightCm; }
public void setMaxHeightCm(Integer maxHeightCm) { this.maxHeightCm = maxHeightCm; }

public Integer getFertilizerFrequencyDays() { return fertilizerFrequencyDays; }
public void setFertilizerFrequencyDays(Integer fertilizerFrequencyDays) { this.fertilizerFrequencyDays = fertilizerFrequencyDays; }

public Integer getPruningFrequencyDays() { return pruningFrequencyDays; }
public void setPruningFrequencyDays(Integer pruningFrequencyDays) { this.pruningFrequencyDays = pruningFrequencyDays; }

public Integer getRepottingFrequencyMonths() { return repottingFrequencyMonths; }
public void setRepottingFrequencyMonths(Integer repottingFrequencyMonths) { this.repottingFrequencyMonths = repottingFrequencyMonths; }

public String getCommonIssues() { return commonIssues; }
public void setCommonIssues(String commonIssues) { this.commonIssues = commonIssues; }

public String getCareTips() { return careTips; }
public void setCareTips(String careTips) { this.careTips = careTips; }

public LocalDateTime getCreatedDate() { return createdDate; }
public void setCreatedDate(LocalDateTime createdDate) { this.createdDate = createdDate; }
}