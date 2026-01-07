package com.yash.poc.dto.response;

import lombok.Data;

import java.util.UUID;

@Data
public class ProductResponse {
    private UUID id;
    private String name;
    private Double price;
    private String description;
}
