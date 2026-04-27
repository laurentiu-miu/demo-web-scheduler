package com.example.demo_web_scheduler.item.model;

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
@Table(name = "item")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Item {
    public Item(UUID requestId, int value) {
        this.requestId = requestId;
        this.value = value;
    }

    @Id
    @GeneratedUuidV7
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "request_id", nullable = false)
    private UUID requestId;

    @Column(name = "value", nullable = false)
    private int value;
}
