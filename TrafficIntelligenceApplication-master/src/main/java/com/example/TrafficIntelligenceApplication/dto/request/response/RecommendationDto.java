package com.example.TrafficIntelligenceApplication.dto.request.response;

import lombok.Data;

@Data
public class RecommendationDto {

    private Long vendorId;

    private String vendorName;

    private String action;
    // INCREASE, DECREASE, PAUSE

    private String reason;

    private double score;
}