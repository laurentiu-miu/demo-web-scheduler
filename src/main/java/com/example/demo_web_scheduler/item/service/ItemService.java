package com.example.demo_web_scheduler.item.service;

import com.example.demo_web_scheduler.item.model.Item;
import com.example.demo_web_scheduler.item.repository.ItemRepository;
import com.github.f4b6a3.uuid.UuidCreator;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ItemService {
    private final ItemRepository itemRepository;
    private final long itemDelayMs;

    public ItemService(ItemRepository itemRepository,
                       @Value("${pipeline.scheduler.item-delay-ms:2000}") long itemDelayMs) {
        this.itemRepository = itemRepository;
        this.itemDelayMs = itemDelayMs;
    }

    public void createItem(UUID requestId, int value) {
        try {
            // latency
            Thread.sleep(itemDelayMs);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Item processing interrupted", e);
        }
        Item item = new Item(UuidCreator.getTimeOrderedEpoch(), requestId, value);
        itemRepository.save(item);
    }
}
