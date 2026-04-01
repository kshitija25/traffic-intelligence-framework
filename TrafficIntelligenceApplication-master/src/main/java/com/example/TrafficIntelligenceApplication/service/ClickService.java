package com.example.TrafficIntelligenceApplication.service;

import com.example.TrafficIntelligenceApplication.entity.Click;
import com.example.TrafficIntelligenceApplication.repo.ClickRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class ClickService {

    @Autowired
    private ClickRepository clickRepo;

    public void createClick(Click click) {
        clickRepo.save(click);
    }
}