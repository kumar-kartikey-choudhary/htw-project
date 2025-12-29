package com.htw.project.service;

import com.htw.project.dto.ProductDto;
import org.jspecify.annotations.Nullable;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface ProductService {
    ProductDto add(ProductDto productDto);

    @Nullable ProductDto findById(Long id);

    @Nullable List<ProductDto> findAll();

    ProductDto update(Long id, ProductDto productDto);

    void delete(Long id);
}
