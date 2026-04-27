package com.example.demo_web_scheduler.request.model;

import com.example.demo_web_scheduler.integration.hibernate.GeneratedUuidV7;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.UUID;


@Entity
@Table(name = "request")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Request {
    public Request(int min, int max) {
        this.min = min;
        this.max = max;
    }

    @Id
    @GeneratedUuidV7
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "min_value", nullable = false)
    private int min;

    @Column(name = "max_value", nullable = false)
    private int max;
}
