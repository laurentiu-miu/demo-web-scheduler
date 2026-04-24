package com.example.demo_web_scheduler.api;

import com.example.demo_web_scheduler.request.service.RequestService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
@RequestMapping("/api/{version}/requests")
public class RequestController {
    private final RequestService requestService;
    @PostMapping(version = "1.0")
    public ResponseEntity<CreateRequestResponse> create(@Valid @RequestBody CreateRequestRequest request) {
        return ResponseEntity.ok(requestService.create(request));
    }
}
