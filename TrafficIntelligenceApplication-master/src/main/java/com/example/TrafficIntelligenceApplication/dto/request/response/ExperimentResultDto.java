package com.example.TrafficIntelligenceApplication.dto.request.response;


import lombok.Data;

@Data
public class ExperimentResultDto {

    private Long experimentId;

    private Long vendorId;

    private double trafficPercentage;

    private double score;

    private String result; // WINNER / LOSER
}