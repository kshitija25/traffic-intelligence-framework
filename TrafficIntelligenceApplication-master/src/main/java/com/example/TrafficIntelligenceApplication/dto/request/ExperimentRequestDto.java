package com.example.TrafficIntelligenceApplication.dto.request;


import lombok.Data;
import java.time.LocalDateTime;

@Data
public class ExperimentRequestDto {

    private String name;

    private LocalDateTime startTime;

    private LocalDateTime endTime;
}
