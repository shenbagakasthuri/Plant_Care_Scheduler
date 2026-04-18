package com.examly.springapp.model;

import lombok.Data;
import javax.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "consultations")
@Data
public class Consultation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relationships
    @ManyToOne
    @JoinColumn(name = "plant_id", nullable = false)
    private Plant plant;

    private Long ownerId;      // Plant owner (User ID)
    private Long specialistId; // Specialist (User ID)

    private LocalDateTime scheduledAt;
    private LocalDateTime completedAt;

    @Enumerated(EnumType.STRING)
    private Status status;

    @Column(columnDefinition = "TEXT")
    private String notes;

    @Column(columnDefinition = "TEXT")
    private String recommendations;

    private Integer rating; // optional feedback score

    public enum Status {
        SCHEDULED, COMPLETED, CANCELLED
    }
}
