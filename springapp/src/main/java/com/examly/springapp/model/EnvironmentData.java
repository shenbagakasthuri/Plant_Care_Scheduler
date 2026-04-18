package com.examly.springapp.model;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "environment_data")
@Data
public class EnvironmentData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relationship with Plant
    @ManyToOne
    @JoinColumn(name = "plant_id", nullable = false)
    private Plant plant;

    private LocalDateTime recordedAt = LocalDateTime.now();

    private Double temperatureCelsius;
    private Double humidityPercent;
    private Double lightLux;
    private Double soilMoisturePercent;
    private Double soilPh;

    @Enumerated(EnumType.STRING)
    private SourceType source;

    @Column(columnDefinition = "TEXT")
    private String notes;

    public enum SourceType {
        MANUAL, SENSOR, API
    }
}

