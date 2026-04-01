package com.example.TrafficIntelligenceApplication.dto.request.response;



import lombok.Data;

@Data
public class VendorInsightDto {

    private Long vendorId;

    private String vendorName;

    private double score;

    private String performanceLevel;
    // HIGH, MEDIUM, LOW

    private double engagementRate;

    private double fraudRate;
}