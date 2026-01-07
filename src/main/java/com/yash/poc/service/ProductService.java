package com.yash.poc.service;

import com.yash.poc.dto.request.ProductRequest;
import com.yash.poc.dto.response.ProductResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.UUID;

public interface ProductService {

    ProductResponse addProduct(ProductRequest request);

    ProductResponse updateProduct(UUID id, ProductRequest request);

    void deleteProduct(UUID id);

    ProductResponse getProductById(UUID id);

    Page<ProductResponse> getAllProducts(Pageable pageable);
}
