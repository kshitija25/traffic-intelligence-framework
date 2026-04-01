package com.example.TrafficIntelligenceApplication.dto.request;


import lombok.Data;

@Data
public class ClickRequestDto {

    private Long vendorId;
    private Long campaignId;

    private String ipAddress;
    private String userAgent;

    private String country;
    private String deviceType;
}