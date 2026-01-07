package com.yash.poc.dto.request;

import lombok.Data;

import java.time.LocalDateTime;
@Data
public class OrderRequest {
    private String customerName;
    private Double totalAmount;
    private LocalDateTime orderDate;
}
