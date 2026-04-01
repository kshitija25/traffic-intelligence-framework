package com.example.TrafficIntelligenceApplication.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "fraud_logs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FraudLog extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String clickId;

    private String reason;

    private String severity; // LOW, MEDIUM, HIGH
}