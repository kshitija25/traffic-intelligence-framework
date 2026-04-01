package com.example.TrafficIntelligenceApplication.mapper;


import com.example.TrafficIntelligenceApplication.dto.request.response.VendorMetricsDto;
import com.example.TrafficIntelligenceApplication.entity.VendorMetrics;

public class VendorMapper {

    public static VendorMetricsDto toDto(VendorMetrics m) {

        VendorMetricsDto dto = new VendorMetricsDto();

        dto.setVendorId(m.getVendorId());
        dto.setTotalClicks(m.getTotalClicks());
        dto.setEngagedClicks(m.getEngagedClicks());
        dto.setBouncedClicks(m.getBouncedClicks());
        dto.setAvgSessionTime(m.getAvgSessionTime());
        dto.setFraudRate(m.getFraudRate());
        dto.setEngagementRate(m.getEngagementRate());
        dto.setScore(m.getScore());

        return dto;
    }
}
