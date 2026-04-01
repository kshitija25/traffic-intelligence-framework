package com.example.TrafficIntelligenceApplication.entity;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "vendor_metrics")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class VendorMetrics extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long vendorId;

    private Integer totalClicks;

    private Integer engagedClicks;

    private Integer bouncedClicks;

    private Double avgSessionTime;

    private Double fraudRate;

    private Double engagementRate;

    private Double score;
}