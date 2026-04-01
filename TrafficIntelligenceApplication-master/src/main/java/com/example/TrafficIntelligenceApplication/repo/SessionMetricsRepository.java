package com.example.TrafficIntelligenceApplication.repo;


import com.example.TrafficIntelligenceApplication.entity.SessionMetrics;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SessionMetricsRepository extends JpaRepository<SessionMetrics, Long> {

    Optional<SessionMetrics> findByClickId(String clickId);

}