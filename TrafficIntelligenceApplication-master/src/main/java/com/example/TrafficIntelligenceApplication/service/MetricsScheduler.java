package com.example.TrafficIntelligenceApplication.service;


import com.example.TrafficIntelligenceApplication.entity.Vendor;
import com.example.TrafficIntelligenceApplication.entity.VendorMetrics;
import com.example.TrafficIntelligenceApplication.repo.VendorMetricsRepository;
import com.example.TrafficIntelligenceApplication.repo.VendorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.*;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@EnableScheduling
public class MetricsScheduler {

    @Autowired private VendorRepository vendorRepo;
    @Autowired private MetricsService metricsService;
    @Autowired private ScoringService scoringService;
    @Autowired private VendorMetricsRepository metricsRepo;

    @Scheduled(fixedRate = 300000)
    public void run() {

        List<Vendor> vendors = vendorRepo.findAll();

        for (Vendor v : vendors) {

            VendorMetrics vm = metricsService.calculateVendorMetrics(v.getId());

            double score = scoringService.calculateScore(vm);
            vm.setScore(score);

            metricsRepo.save(vm);
        }

        System.out.println("Scoring pipeline executed");
    }
}
