package com.example.urbanops.repository;

import com.example.urbanops.model.TrafficData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrafficRepository extends JpaRepository<TrafficData, Long> {
}