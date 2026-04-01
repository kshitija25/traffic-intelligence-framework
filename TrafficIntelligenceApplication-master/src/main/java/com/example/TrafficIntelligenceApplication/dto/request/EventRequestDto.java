package com.example.TrafficIntelligenceApplication.dto.request;


import lombok.Data;

@Data
public class EventRequestDto {

    private String clickId;

    private String eventType;
    // PAGE_VIEW, SCROLL, CLICK, EXIT, ENGAGED_10S

    private Long timestamp;
}