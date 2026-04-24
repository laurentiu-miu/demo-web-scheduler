package com.example.demo_web_scheduler.request.service;

import com.example.demo_web_scheduler.api.CreateRequestRequest;
import com.example.demo_web_scheduler.api.CreateRequestResponse;
import com.example.demo_web_scheduler.request.model.Request;
import com.example.demo_web_scheduler.request.model.RequestStatus;
import com.example.demo_web_scheduler.request.model.RequestStatusType;
import com.example.demo_web_scheduler.request.repository.RequestRepository;
import com.example.demo_web_scheduler.request.repository.RequestStatusRepository;
import com.github.f4b6a3.uuid.UuidCreator;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class RequestService {
    private final RequestRepository requestRepo;
    private final RequestStatusRepository statusRepo;
    @Transactional
    public CreateRequestResponse create(CreateRequestRequest req) {

        var requestId = UuidCreator.getTimeOrderedEpoch();

        var request = new Request(requestId, req.min(), req.max());
        requestRepo.save(request);

        var status = new RequestStatus(
                UuidCreator.getTimeOrderedEpoch(),
                requestId,
                RequestStatusType.REQUEST_CREATED
        );
        statusRepo.save(status);
        return new CreateRequestResponse(requestId);
    }
}
