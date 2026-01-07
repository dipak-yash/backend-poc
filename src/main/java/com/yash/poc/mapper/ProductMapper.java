package com.yash.poc.mapper;

import com.yash.poc.dto.request.ProductRequest;
import com.yash.poc.dto.response.ProductResponse;
import com.yash.poc.entity.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    @Mapping(target = "id", ignore = true)
    Product toEntity(ProductRequest request);
    ProductResponse toResponse(Product product); }
