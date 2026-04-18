package com.examly.springapp.model;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "health_records")
@Data   // Lombok generates all boilerplate
public class HealthRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "plant_id", nullable = false)
    private Plant plant;

    private Long specialistId;
    private LocalDateTime assessmentDate;

    @Enumerated(EnumType.STRING)
    private HealthStatus overallHealth;

    @Column(columnDefinition = "TEXT")
    private String symptoms;

    @Column(columnDefinition = "TEXT")
    private String issues;

    @Column(columnDefinition = "TEXT")
    private String treatments;

    @Enumerated(EnumType.STRING)
    private RecoveryStatus recoveryStatus;

    private LocalDateTime createdDate = LocalDateTime.now();
    private LocalDateTime updatedDate = LocalDateTime.now();

    public enum HealthStatus {
        EXCELLENT, GOOD, FAIR, POOR, CRITICAL
    }

    public enum RecoveryStatus {
        ONGOING, RECOVERED, NOT_RECOVERED
    }
}



