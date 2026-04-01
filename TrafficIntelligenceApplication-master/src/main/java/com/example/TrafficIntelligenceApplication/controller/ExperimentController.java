package com.example.TrafficIntelligenceApplication.controller;


import com.example.TrafficIntelligenceApplication.entity.VendorMetrics;
import com.example.TrafficIntelligenceApplication.repo.VendorMetricsRepository;
import com.example.TrafficIntelligenceApplication.service.ExperimentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/experiment")
public class ExperimentController {

    @Autowired
    private ExperimentService experimentService;

    @Autowired
    private VendorMetricsRepository metricsRepo;

    @GetMapping("/allocate")
    public Map<Long, Double> allocateTraffic() {

        List<VendorMetrics> vendors = metricsRepo.findAll();

        return experimentService.allocateTraffic(vendors);
    }
}