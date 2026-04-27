package com.example.demo_web_scheduler.request.model;

import com.example.demo_web_scheduler.integration.hibernate.GeneratedUuidV7;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(
        name = "request_status",
        uniqueConstraints = {
                @UniqueConstraint(columnNames = {"request_id", "status"})
        }
)
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class RequestStatus {
    public RequestStatus(UUID requestId, RequestStatusType status) {
        this.requestId = requestId;
        this.status = status;
    }

    @Id
    @GeneratedUuidV7
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "request_id", nullable = false)
    private UUID requestId;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private RequestStatusType status;
}
