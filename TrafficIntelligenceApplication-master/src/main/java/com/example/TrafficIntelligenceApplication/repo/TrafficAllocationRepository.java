package com.example.TrafficIntelligenceApplication.repo;

import com.example.TrafficIntelligenceApplication.entity.TrafficAllocation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TrafficAllocationRepository extends JpaRepository<TrafficAllocation, Long> {

    List<TrafficAllocation> findByExperimentId(Long experimentId);

    List<TrafficAllocation> findByVendorId(Long vendorId);

}
