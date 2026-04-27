package com.example.demo_web_scheduler.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "pipeline.scheduler")
@Data
public class SchedulerProperties {
    private int batchSize = 2;
    private long fixedDelayMs = 5000;
    private long itemDelayMs = 2000;
}