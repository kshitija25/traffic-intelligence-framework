package com.example.TrafficIntelligenceApplication.entity;

import jakarta.persistence.*;
import lombok.*;


import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "clicks")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Click extends BaseEntity {

    @Id
    private String id; // UUID

    private Long vendorId;
    private Long campaignId;

    private String ipAddress;
    private String userAgent;

    private String country;
    private String deviceType;
}