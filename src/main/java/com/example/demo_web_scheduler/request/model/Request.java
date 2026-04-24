package com.example.demo_web_scheduler.request.model;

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
    @Id
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "min_value", nullable = false)
    private int min;

    @Column(name = "max_value", nullable = false)
    private int max;
}
