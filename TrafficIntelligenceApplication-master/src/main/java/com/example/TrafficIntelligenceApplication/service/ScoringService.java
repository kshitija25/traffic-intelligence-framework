package com.example.TrafficIntelligenceApplication.service;


import com.example.TrafficIntelligenceApplication.entity.VendorMetrics;
import org.springframework.stereotype.Service;

@Service
public class ScoringService {

    public double calculateScore(VendorMetrics m) {

        return (0.4 * m.getEngagementRate()) +
                (0.2 * (1 - ((double)m.getBouncedClicks() / m.getTotalClicks()))) +
                (0.2 * m.getAvgSessionTime() / 10000) +
                (0.2 * (1 - m.getFraudRate()));
    }
}