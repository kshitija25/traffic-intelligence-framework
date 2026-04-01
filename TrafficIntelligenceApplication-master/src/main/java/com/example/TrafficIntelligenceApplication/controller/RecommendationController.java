package com.example.TrafficIntelligenceApplication.controller;

import com.example.TrafficIntelligenceApplication.dto.request.response.RecommendationDto;
import com.example.TrafficIntelligenceApplication.entity.VendorMetrics;
import com.example.TrafficIntelligenceApplication.repo.VendorMetricsRepository;
import com.example.TrafficIntelligenceApplication.service.RecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/recommendations")
public class RecommendationController {

    @Autowired
    private VendorMetricsRepository metricsRepo;

    @Autowired
    private RecommendationService recommendationService;

    @GetMapping
    public List<RecommendationDto> getRecommendations() {

        List<VendorMetrics> list = metricsRepo.findAll();
        List<RecommendationDto> result = new ArrayList<>();

        for (VendorMetrics vm : list) {

            RecommendationDto dto = new RecommendationDto();

            dto.setVendorId(vm.getVendorId());
            dto.setScore(vm.getScore());
            dto.setAction(recommendationService.getAction(vm));
            dto.setReason("Based on engagement & fraud analysis");

            result.add(dto);
        }

        return result;
    }
}
