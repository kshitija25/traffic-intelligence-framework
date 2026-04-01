package com.example.TrafficIntelligenceApplication.controller;


import com.example.TrafficIntelligenceApplication.dto.request.EventRequestDto;
import com.example.TrafficIntelligenceApplication.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/event")
public class EventController {

    @Autowired
    private EventService eventService;

    @PostMapping
    public ResponseEntity<?> collectEvent(@RequestBody EventRequestDto dto) {
        eventService.saveEvent(dto);
        return ResponseEntity.ok("Event recorded");
    }
}
