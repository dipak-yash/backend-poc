package com.yash.poc.dto.response;

import java.time.LocalDateTime;

public class ErrorResponseDto {
    private String message;
    private String details;
    private LocalDateTime timestamp;

    public ErrorResponseDto(String message, String details) {
        this.message = message;
        this.details = details;
        this.timestamp = LocalDateTime.now();
    }
}
