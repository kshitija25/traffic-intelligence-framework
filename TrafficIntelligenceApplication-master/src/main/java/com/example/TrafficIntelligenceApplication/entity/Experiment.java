package com.example.TrafficIntelligenceApplication.entity;



import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "experiments")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Experiment extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String status; // RUNNING, COMPLETED

    private LocalDateTime startTime;

    private LocalDateTime endTime;
}
