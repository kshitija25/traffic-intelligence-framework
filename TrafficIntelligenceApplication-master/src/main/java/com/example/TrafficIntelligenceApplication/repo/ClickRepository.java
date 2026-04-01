package com.example.TrafficIntelligenceApplication.repo;

import com.example.TrafficIntelligenceApplication.entity.Click;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClickRepository extends JpaRepository<Click, String> {

    List<Click> findByVendorId(Long vendorId);

    List<Click> findByCampaignId(Long campaignId);

    long countByVendorId(Long vendorId);

}