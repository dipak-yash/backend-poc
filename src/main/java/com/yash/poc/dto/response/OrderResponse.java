package com.yash.poc.dto.response;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
public class OrderResponse {
    private UUID id;
    private String customerName;
    private Double totalAmount;
    private LocalDateTime orderDate;
}
