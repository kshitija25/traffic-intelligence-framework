package com.example.TrafficIntelligenceApplication.repo;

import com.example.TrafficIntelligenceApplication.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {

    List<Event> findByClickId(String clickId);

    List<Event> findByEventType(String eventType);

    long countByClickId(String clickId);

}