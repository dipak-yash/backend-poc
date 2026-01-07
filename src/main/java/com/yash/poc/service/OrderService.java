package com.yash.poc.service;

import com.yash.poc.dto.request.OrderRequest;
import com.yash.poc.dto.response.OrderResponse;

import java.util.List;
import java.util.UUID;

public interface OrderService {
    OrderResponse addOrder(OrderRequest request);

    OrderResponse updateOrder(UUID id, OrderRequest request);

    void deleteOrder(UUID id);

    OrderResponse getOrderById(UUID id);

    List<OrderResponse> getAllOrders();
}
