package com.example.TrafficIntelligenceApplication.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "session_metrics")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SessionMetrics extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String clickId;

    private Long sessionDuration; // ms

    private Boolean bounced;

    private Boolean engaged;

    private Integer eventCount;

    private Double scrollDepth;

    private Boolean fraud;
}
