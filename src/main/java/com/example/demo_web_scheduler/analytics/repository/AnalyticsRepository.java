package com.example.demo_web_scheduler.analytics.repository;

import com.example.demo_web_scheduler.analytics.model.Analytics;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AnalyticsRepository extends JpaRepository<Analytics, UUID> {
}
