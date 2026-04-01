package com.example.TrafficIntelligenceApplication.service;

import com.example.TrafficIntelligenceApplication.entity.VendorMetrics;
import org.springframework.stereotype.Service;

@Service
public class RecommendationService {

    public String getAction(VendorMetrics m) {

        if (m.getScore() > 0.7) return "INCREASE";
        if (m.getScore() > 0.4) return "MONITOR";
        return "DECREASE";
    }
}