package com.yash.poc.mapper;

import com.yash.poc.dto.request.OrderRequest;
import com.yash.poc.dto.response.OrderResponse;
import com.yash.poc.entity.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    @Mapping(target = "id", ignore = true)
    Order toEntity(OrderRequest request);

    OrderResponse toResponse(Order order);
}