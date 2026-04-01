package com.example.TrafficIntelligenceApplication.service;

import com.example.TrafficIntelligenceApplication.dto.request.EventRequestDto;
import com.example.TrafficIntelligenceApplication.entity.Event;
import com.example.TrafficIntelligenceApplication.repo.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepo;

    public void saveEvent(EventRequestDto dto) {

        Event event = new Event();
        event.setClickId(dto.getClickId());
        event.setEventType(dto.getEventType());

        eventRepo.save(event);
    }
}