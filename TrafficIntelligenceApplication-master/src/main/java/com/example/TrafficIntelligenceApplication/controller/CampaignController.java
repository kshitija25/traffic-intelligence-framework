package com.example.TrafficIntelligenceApplication.controller;

import com.example.TrafficIntelligenceApplication.entity.Campaign;
import com.example.TrafficIntelligenceApplication.repo.CampaignRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/campaigns")
public class CampaignController {

    @Autowired
    private CampaignRepository repo;

    @PostMapping
    public Campaign create(@RequestBody Campaign c) {
        return repo.save(c);
    }

    @GetMapping
    public List<Campaign> getAll() {
        return repo.findAll();
    }
}
