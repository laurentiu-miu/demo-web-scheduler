package com.example.demo_web_scheduler.request.repository;

import com.example.demo_web_scheduler.request.model.RequestStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface RequestStatusRepository extends JpaRepository<RequestStatus, UUID> {
}
