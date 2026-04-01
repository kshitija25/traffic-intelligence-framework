package com.example.TrafficIntelligenceApplication.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "recommendations")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Recommendation extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long vendorId;

    private String action; // INCREASE, DECREASE, PAUSE

    private String reason;

    private Double score;
}