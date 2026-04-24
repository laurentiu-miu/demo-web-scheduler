package com.example.demo_web_scheduler.request.scheduler;

import com.example.demo_web_scheduler.config.SchedulerProperties;
import com.example.demo_web_scheduler.item.service.ItemService;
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
import java.util.concurrent.atomic.AtomicBoolean;

@Component
@AllArgsConstructor
@Log4j2
public class RequestItemGeneratorScheduler {
    private final RequestRepository requestRepository;
    private final RequestStatusRepository statusRepository;
    private final ItemService itemService;
    private final TransactionTemplate transactionTemplate;
    private final SchedulerProperties schedulerProperties;

    private final AtomicBoolean running = new AtomicBoolean(false);

    @Scheduled(fixedDelayString = "${pipeline.scheduler.fixed-delay-ms:5000}")
    public void execute() {
        log.info("Request Scheduled start");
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
            log.info("Request Scheduled end");
        }
    }

    private boolean processNextBatch() {
        return Boolean.TRUE.equals(transactionTemplate.execute(status -> {
            List<Request> batch = claimNextBatch();
            log.info("Scheduled batch:{}",batch.size());
            if (batch.isEmpty()) {
                return false;
            }
            for (Request request : batch) {
                processRequest(request);
            }
            return true;
        }));
    }

    private List<Request> claimNextBatch() {
        return requestRepository.lockBatch(schedulerProperties.getBatchSize());
    }

    private void processRequest(Request request) {
        for (int value = request.getMin(); value <= request.getMax(); value++) {
            itemService.createItem(request.getId(), value);
        }
        log.info("Scheduled request:{} items:{}",request.getId(), request.getMax() - request.getMin());
        statusRepository.save(new RequestStatus(UuidCreator.getTimeOrderedEpoch(), request.getId(), RequestStatusType.ITEMS_GENERATED));
    }
}
