package com.example.demo_web_scheduler.request.repository;

import com.example.demo_web_scheduler.request.model.Request;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.UUID;

public interface RequestRepository extends JpaRepository<Request, UUID> {
    @Query(value = """
        SELECT r.*
        FROM request r
        WHERE EXISTS (
            SELECT 1 FROM request_status s
            WHERE s.request_id = r.id
              AND s.status = 'REQUEST_CREATED'
        )
        AND NOT EXISTS (
            SELECT 1 FROM request_status s
            WHERE s.request_id = r.id
              AND s.status = 'ITEMS_GENERATED'
        )
        ORDER BY r.id
        FOR UPDATE SKIP LOCKED
        LIMIT :batchSize
    """, nativeQuery = true)
    List<Request> lockBatch(@Param("batchSize") int batchSize);


    @Query(value = """
        SELECT r.*
        FROM request r
        WHERE EXISTS (
            SELECT 1
            FROM request_status s
            WHERE s.request_id = r.id
              AND s.status = 'ITEMS_GENERATED'
        )
        AND NOT EXISTS (
            SELECT 1
            FROM request_status s
            WHERE s.request_id = r.id
              AND s.status = 'ANALYTICS_CREATED'
        )
        ORDER BY r.id
        FOR UPDATE SKIP LOCKED
        LIMIT :batchSize
        """, nativeQuery = true)
    List<Request> lockBatchForAnalytics(@Param("batchSize") int batchSize);
}
