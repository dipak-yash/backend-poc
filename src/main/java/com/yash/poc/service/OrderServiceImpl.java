package com.yash.poc.service;

import com.yash.poc.dto.request.OrderRequest;
import com.yash.poc.dto.response.OrderResponse;
import com.yash.poc.entity.Order;
import com.yash.poc.exception.PocServiceException;
import com.yash.poc.mapper.OrderMapper;
import com.yash.poc.repository.OrderRepository;
import com.yash.poc.utility.ResponseMessages;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class OrderServiceImpl implements OrderService {
    private final OrderRepository repository;
    private final OrderMapper mapper;

    public OrderServiceImpl(OrderRepository repository, OrderMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public OrderResponse addOrder(OrderRequest request) {
        Order order = mapper.toEntity(request);
        Order saved = repository.save(order);
        return mapper.toResponse(saved);
    }

    @Override
    public OrderResponse updateOrder(UUID id, OrderRequest request) {
        Order order = repository.findById(id).orElseThrow(() ->
                new PocServiceException(
                        String.format(ResponseMessages.ORDER_NOT_FOUND, id)));
        order.setCustomerName(request.getCustomerName());
        order.setTotalAmount(request.getTotalAmount());
        order.setOrderDate(request.getOrderDate());
        Order updated = repository.save(order);
        return mapper.toResponse(updated);
    }

    @Override
    public void deleteOrder(UUID id) {
        if (!repository.existsById(id)) {
            throw new PocServiceException(
                    String.format(ResponseMessages.ORDER_NOT_FOUND, id));
        }
        repository.deleteById(id);
    }

    @Override
    public OrderResponse getOrderById(UUID id) {
        Order order = repository.findById(id).
                orElseThrow(() -> new PocServiceException(
                        String.format(ResponseMessages.ORDER_NOT_FOUND, id)));
        return mapper.toResponse(order);
    }

    @Override
    public List<OrderResponse> getAllOrders() {
        return repository.findAll().stream().map(mapper::toResponse).toList();
    }
}
