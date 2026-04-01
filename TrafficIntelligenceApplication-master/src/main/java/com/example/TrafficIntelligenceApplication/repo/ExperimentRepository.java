package com.example.TrafficIntelligenceApplication.repo;


import com.example.TrafficIntelligenceApplication.entity.Experiment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ExperimentRepository extends JpaRepository<Experiment, Long> {

    List<Experiment> findByStatus(String status);

}