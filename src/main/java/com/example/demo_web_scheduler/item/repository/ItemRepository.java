package com.example.demo_web_scheduler.item.repository;

import com.example.demo_web_scheduler.item.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ItemRepository extends JpaRepository<Item, UUID> {
}
