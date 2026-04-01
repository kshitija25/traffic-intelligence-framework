package com.example.TrafficIntelligenceApplication.service;


import com.example.TrafficIntelligenceApplication.entity.Click;
import com.example.TrafficIntelligenceApplication.entity.SessionMetrics;
import com.example.TrafficIntelligenceApplication.entity.VendorMetrics;
import com.example.TrafficIntelligenceApplication.repo.ClickRepository;
import com.example.TrafficIntelligenceApplication.repo.SessionMetricsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MetricsService {

    @Autowired private ClickRepository clickRepo;
    @Autowired private SessionMetricsRepository sessionRepo;

    public VendorMetrics calculateVendorMetrics(Long vendorId) {

        List<Click> clicks = clickRepo.findByVendorId(vendorId);

        int total = clicks.size();
        int engaged = 0;
        int bounced = 0;
        int fraudCount = 0;

        long totalTime = 0;

        for (Click c : clicks) {

            SessionMetrics sm = sessionRepo.findByClickId(c.getId()).orElse(null);
            if (sm == null) continue;

            if (sm.getEngaged()) engaged++;
            if (sm.getBounced()) bounced++;
            if (Boolean.TRUE.equals(sm.getFraud())) fraudCount++;

            totalTime += sm.getSessionDuration();
        }

        VendorMetrics vm = new VendorMetrics();
        vm.setVendorId(vendorId);
        vm.setTotalClicks(total);
        vm.setEngagedClicks(engaged);
        vm.setBouncedClicks(bounced);
        vm.setAvgSessionTime((double) (total == 0 ? 0 : totalTime / total));
        vm.setFraudRate(total == 0 ? 0 : (double) fraudCount / total);
        vm.setEngagementRate(total == 0 ? 0 : (double) engaged / total);

        return vm;
    }
}
