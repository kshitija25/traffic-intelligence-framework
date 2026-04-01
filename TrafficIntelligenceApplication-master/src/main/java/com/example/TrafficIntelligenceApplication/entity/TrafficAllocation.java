package com.example.TrafficIntelligenceApplication.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "traffic_allocation")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TrafficAllocation extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long experimentId;

    private Long vendorId;

    private Double trafficPercentage;

    private Double scoreAtAllocation;
}