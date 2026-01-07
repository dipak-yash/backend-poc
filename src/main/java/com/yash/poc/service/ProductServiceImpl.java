package com.yash.poc.service;

import com.yash.poc.dto.request.ProductRequest;
import com.yash.poc.dto.response.ProductResponse;
import com.yash.poc.entity.Product;
import com.yash.poc.exception.PocServiceException;
import com.yash.poc.mapper.ProductMapper;
import com.yash.poc.repository.ProductRepository;
import com.yash.poc.utility.ResponseMessages;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;
    private final ProductMapper mapper;

    public ProductServiceImpl(ProductRepository repository, ProductMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public ProductResponse addProduct(ProductRequest request) {
        Product product = mapper.toEntity(request);
        Product saved = repository.save(product);
        return mapper.toResponse(saved);
    }

    @Override
    public ProductResponse updateProduct(UUID id, ProductRequest request) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new PocServiceException(
                        String.format(ResponseMessages.PRODUCT_NOT_FOUND, id)));
        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setDescription(request.getDescription());
        Product updated = repository.save(product);
        return mapper.toResponse(updated);
    }

    @Override
    public void deleteProduct(UUID id) {
        boolean exists = repository.existsById(id);
        if (!exists) {
            throw new PocServiceException(
                    String.format(ResponseMessages.PRODUCT_NOT_FOUND, id));
        }
        repository.deleteById(id);
    }

    @Override
    public ProductResponse getProductById(UUID id) {
        Product product = repository.findById(id)
                .orElseThrow(() -> new PocServiceException(
                        String.format(ResponseMessages.PRODUCT_NOT_FOUND, id)));
        return mapper.toResponse(product);
    }

    @Override
    public Page<ProductResponse> getAllProducts(Pageable pageable) {
        return repository.findAll(pageable)
                .map(mapper::toResponse);
    }

}