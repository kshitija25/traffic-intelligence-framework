package com.example.TrafficIntelligenceApplication.controller;


import com.example.TrafficIntelligenceApplication.entity.SessionMetrics;
import com.example.TrafficIntelligenceApplication.service.SessionMetricsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/session")
public class SessionController {

    @Autowired
    private SessionMetricsService sessionService;

    @PostMapping("/{clickId}")
    public SessionMetrics process(@PathVariable String clickId) {
        return sessionService.processSession(clickId);
    }
}
