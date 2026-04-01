package com.example.TrafficIntelligenceApplication.controller;


import com.example.TrafficIntelligenceApplication.entity.SessionMetrics;
import com.example.TrafficIntelligenceApplication.service.FraudDetectionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/fraud")
public class FraudController {

    @Autowired
    private FraudDetectionService fraudService;

    @PostMapping("/check")
    public String checkFraud(@RequestBody SessionMetrics sm) {

        boolean fraud = fraudService.detectFraud(sm);

        return fraud ? "FRAUD DETECTED" : "CLEAN TRAFFIC";
    }
}
