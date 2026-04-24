package com.example.demo_web_scheduler.item.repository;

import com.example.demo_web_scheduler.item.model.Item;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface ItemRepository extends JpaRepository<Item, UUID> {
    List<Item> findAllByRequestId(@Param("requestId") UUID requestId);
}
