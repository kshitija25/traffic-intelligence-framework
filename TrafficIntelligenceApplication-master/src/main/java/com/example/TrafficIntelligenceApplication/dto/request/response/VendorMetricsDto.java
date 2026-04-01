package com.example.TrafficIntelligenceApplication.dto.request.response;



import lombok.Data;

@Data
public class VendorMetricsDto {

    private Long vendorId;

    private int totalClicks;

    private int engagedClicks;

    private int bouncedClicks;

    private double avgSessionTime;

    private double fraudRate;

    private double engagementRate;

    private double score;
}
