package com.example.TrafficIntelligenceApplication.service;

import com.example.TrafficIntelligenceApplication.entity.FraudLog;
import com.example.TrafficIntelligenceApplication.entity.SessionMetrics;
import com.example.TrafficIntelligenceApplication.repo.FraudLogRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FraudDetectionService {

    @Autowired
    private FraudLogRepository fraudRepo;

    public boolean detectFraud(SessionMetrics sm) {

        boolean fraud = false;
        String reason = "";

        Long duration = sm.getSessionDuration() != null ? sm.getSessionDuration() : 0;
        Integer eventCount = sm.getEventCount() != null ? sm.getEventCount() : 0;

        if (duration < 2000) {
            fraud = true;
            reason = "Very low session time";
        }

        if (eventCount == 0) {
            fraud = true;
            reason = "No events detected";
        }

        if (fraud) {
            FraudLog log = new FraudLog();
            log.setClickId(sm.getClickId());
            log.setReason(reason);
            log.setSeverity("HIGH");

            fraudRepo.save(log);
        }

        return fraud;
    }
}