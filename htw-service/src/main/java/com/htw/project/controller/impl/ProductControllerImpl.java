package com.htw.project.controller.impl;

import com.htw.project.controller.ProductController;
import com.htw.project.dto.ProductDto;
import com.htw.project.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@Primary
@RequestMapping(path = "products")
public class ProductControllerImpl implements ProductController{

    private final ProductService productService;

    @Autowired
    public ProductControllerImpl(ProductService productService)
    {
        this.productService = productService;
    }


    @Override
    public ResponseEntity<ProductDto> add(ProductDto productDto) {
        return new ResponseEntity<>(this.productService.add(productDto) , HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<ProductDto> findById(Long id) {
        return ResponseEntity.ok(this.productService.findById(id));
    }

    @Override
    public ResponseEntity<List<ProductDto>> findAll() {
        return ResponseEntity.ok(this.productService.findAll());
    }

    @Override
    public ResponseEntity<ProductDto> update(Long id, ProductDto productDto) {
        return ResponseEntity.ok(this.productService.update(id,productDto));
    }

    @Override
    public void delete(Long id) {
    this.productService.delete(id);
    }
}
