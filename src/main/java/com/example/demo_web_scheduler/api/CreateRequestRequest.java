package com.example.demo_web_scheduler.api;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;

public record CreateRequestRequest(
        @Min(value = 1, message = "min must be greater than or equal to 1")
        @Max(value = 100, message = "min must be less than or equal to 100")
        int min,

        @Min(value = 1, message = "max must be greater than or equal to 1")
        @Max(value = 100, message = "max must be less than or equal to 100")
        int max
) {}