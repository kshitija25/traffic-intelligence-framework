package com.example.TrafficIntelligenceApplication.service;

import com.example.TrafficIntelligenceApplication.entity.VendorMetrics;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class ExperimentService {

    public Map<Long, Double> allocateTraffic(List<VendorMetrics> vendors) {

        Map<Long, Double> allocation = new HashMap<>();

        vendors.sort((a, b) -> Double.compare(b.getScore(), a.getScore()));

        int top = (int) (vendors.size() * 0.2);

        for (int i = 0; i < vendors.size(); i++) {

            if (i < top) {
                allocation.put(vendors.get(i).getVendorId(), 0.7 / top);
            } else {
                allocation.put(vendors.get(i).getVendorId(), 0.3 / (vendors.size() - top));
            }
        }

        return allocation;
    }
}
