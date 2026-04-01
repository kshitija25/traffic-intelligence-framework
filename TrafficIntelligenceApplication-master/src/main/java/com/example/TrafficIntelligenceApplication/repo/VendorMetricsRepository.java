package com.example.TrafficIntelligenceApplication.repo;

import com.example.TrafficIntelligenceApplication.entity.VendorMetrics;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VendorMetricsRepository extends JpaRepository<VendorMetrics, Long> {

    Optional<VendorMetrics> findByVendorId(Long vendorId);

    List<VendorMetrics> findAllByOrderByScoreDesc();

}