package com.example.TrafficIntelligenceApplication.controller;

import com.example.TrafficIntelligenceApplication.entity.Vendor;
import com.example.TrafficIntelligenceApplication.entity.VendorMetrics;
import com.example.TrafficIntelligenceApplication.repo.VendorRepository;
import com.example.TrafficIntelligenceApplication.service.MetricsService;
import com.example.TrafficIntelligenceApplication.service.ScoringService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/vendors")
public class VendorController {

    @Autowired
    private VendorRepository vendorRepo;

    @Autowired
    private MetricsService metricsService;

    @Autowired
    private ScoringService scoringService;


    @PostMapping
    public Vendor createVendor(@RequestBody Vendor vendor) {
        return vendorRepo.save(vendor);
    }

    @GetMapping
    public List<Vendor> getAll() {
        return vendorRepo.findAll();
    }


    @GetMapping("/{vendorId}/metrics")
    public VendorMetrics getMetrics(@PathVariable Long vendorId) {
        return metricsService.calculateVendorMetrics(vendorId);
    }

    @GetMapping("/{vendorId}/score")
    public double getScore(@PathVariable Long vendorId) {
        VendorMetrics vm = metricsService.calculateVendorMetrics(vendorId);
        return scoringService.calculateScore(vm);
    }
}