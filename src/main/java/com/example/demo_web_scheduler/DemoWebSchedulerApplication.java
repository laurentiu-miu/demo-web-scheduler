package com.example.demo_web_scheduler;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class DemoWebSchedulerApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoWebSchedulerApplication.class, args);
	}

}
