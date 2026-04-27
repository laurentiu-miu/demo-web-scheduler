package com.example.demo_web_scheduler.analytics.model;

import com.example.demo_web_scheduler.integration.hibernate.GeneratedUuidV7;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "analytics")
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Analytics {

    public Analytics(UUID requestId, long result, List<UUID> processedItemIds) {
        this.requestId = requestId;
        this.result = result;
        this.processedItemIds = processedItemIds;
    }

    @Id
    @GeneratedUuidV7
    @Column(name = "id", nullable = false, updatable = false)
    private UUID id;

    @Column(name = "request_id", nullable = false)
    private UUID requestId;

    @Column(name = "result", nullable = false)
    private long result;

    @ElementCollection
    @CollectionTable(name = "analytics_items", joinColumns = @JoinColumn(name = "analytics_id"))
    @Column(name = "item_id")
    private List<UUID> processedItemIds;
}
