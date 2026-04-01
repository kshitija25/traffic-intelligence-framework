package com.example.TrafficIntelligenceApplication.repo;

import com.example.TrafficIntelligenceApplication.entity.FraudLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FraudLogRepository extends JpaRepository<FraudLog, Long> {

    List<FraudLog> findByClickId(String clickId);

    long countBySeverity(String severity);

}