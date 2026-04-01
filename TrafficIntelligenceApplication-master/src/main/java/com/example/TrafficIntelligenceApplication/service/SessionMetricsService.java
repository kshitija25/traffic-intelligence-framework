package com.example.TrafficIntelligenceApplication.service;


import com.example.TrafficIntelligenceApplication.entity.Event;
import com.example.TrafficIntelligenceApplication.entity.SessionMetrics;
import com.example.TrafficIntelligenceApplication.repo.EventRepository;
import com.example.TrafficIntelligenceApplication.repo.SessionMetricsRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SessionMetricsService {

    @Autowired
    private EventRepository eventRepo;

    @Autowired
    private SessionMetricsRepository sessionRepo;

    public SessionMetrics processSession(String clickId) {

        List<Event> events = eventRepo.findByClickId(clickId);

        if (events.isEmpty()) return null;

        long start = events.get(0).getCreatedAt().atZone(java.time.ZoneId.systemDefault()).toInstant().toEpochMilli();
        long end = events.get(events.size() - 1).getCreatedAt().atZone(java.time.ZoneId.systemDefault()).toInstant().toEpochMilli();

        long duration = end - start;

        boolean engaged = events.stream()
                .anyMatch(e -> e.getEventType().contains("ENGAGED"));

        boolean bounced = duration < 3000;

        SessionMetrics sm = new SessionMetrics();
        sm.setClickId(clickId);
        sm.setSessionDuration(duration);
        sm.setEventCount(events.size());
        sm.setEngaged(engaged);
        sm.setBounced(bounced);

        return sessionRepo.save(sm);
    }
}