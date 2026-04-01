package com.example.TrafficIntelligenceApplication.entity;

import jakarta.persistence.*;
import lombok.*;


@Entity
@Table(name = "vendors")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Vendor extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String status; // ACTIVE, PAUSED, BLOCKED

    private Double trustScore;
}