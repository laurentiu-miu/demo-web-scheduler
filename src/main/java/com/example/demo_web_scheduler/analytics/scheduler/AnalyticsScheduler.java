package com.example.demo_web_scheduler.analytics.scheduler;

import com.example.demo_web_scheduler.analytics.model.Analytics;
import com.example.demo_web_scheduler.analytics.repository.AnalyticsRepository;
import com.example.demo_web_scheduler.config.SchedulerProperties;
import com.example.demo_web_scheduler.item.model.Item;
import com.example.demo_web_scheduler.item.repository.ItemRepository;
import com.example.demo_web_scheduler.request.model.Request;
import com.example.demo_web_scheduler.request.model.RequestStatus;
import com.example.demo_web_scheduler.request.model.RequestStatusType;
import com.example.demo_web_scheduler.request.repository.RequestRepository;
import com.example.demo_web_scheduler.request.repository.RequestStatusRepository;
import com.github.f4b6a3.uuid.UuidCreator;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.support.TransactionTemplate;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;

@Component
@AllArgsConstructor
@Log4j2
public class AnalyticsScheduler {
    private final RequestRepository requestRepository;
    private final RequestStatusRepository statusRepository;
    private final ItemRepository itemRepository;
    private final AnalyticsRepository analyticsRepository;
    private final TransactionTemplate transactionTemplate;
    private final SchedulerProperties schedulerProperties;

    private final AtomicBoolean running = new AtomicBoolean(false);

    @Scheduled(fixedDelayString = "${pipeline.scheduler.fixed-delay-ms:5000}")
    public void execute() {
        log.info("Analytics Scheduled start");
        if (!running.compareAndSet(false, true)) {
            return;
        }
        try {
            boolean pending = true;
            while (pending) {
                pending = processNextBatch();
            }
        } finally {
            running.set(false);
            log.info("Analytics Scheduled end");
        }
    }

    private boolean processNextBatch() {
        return Boolean.TRUE.equals(transactionTemplate.execute(status -> {
            List<Request> batch = requestRepository.lockBatchForAnalytics(schedulerProperties.getBatchSize());
            if (batch.isEmpty()) {
                return false;
            }
            for (Request request : batch) {
                processRequest(request);
            }
            return true;
        }));
    }

    private void processRequest(Request request) {
        List<Item> items = itemRepository.findAllByRequestId(request.getId());

        long result = items.stream()
                .mapToLong(Item::getValue)
                .sum();

        log.info("Analytics request:{} sum:{}",request.getId(), result);

        List<UUID> itemIds = items.stream()
                .map(Item::getId)
                .collect(Collectors.toList());

        Analytics analytics = new Analytics(UuidCreator.getTimeOrderedEpoch(), request.getId(), result, itemIds);
        analyticsRepository.save(analytics);
        statusRepository.save(new RequestStatus(UuidCreator.getTimeOrderedEpoch(), request.getId(), RequestStatusType.ANALYTICS_CREATED));
    }
}
