package com.htw.project.service.impl;

import com.htw.project.dto.CustomerDto;
import com.htw.project.dto.ProductDto;
import com.htw.project.entities.Customer;
import com.htw.project.entities.Product;
import com.htw.project.repository.ProductRepository;
import com.htw.project.service.ProductService;
import com.htw.project.utility.MapperUtility;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Slf4j
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    @Autowired
    public ProductServiceImpl(ProductRepository productRepository)
    {
        this.productRepository = productRepository;
    }

    @Override
    public ProductDto add(ProductDto productDto) {
        log.info("Inside @class ProductServiceImpl @method add");
        if(productDto.getProductId() != null)
        {
            this.update(productDto.getProductId(), productDto);
        }
        Product product = MapperUtility.convert(productDto, Product.class);
        product = this.productRepository.saveAndFlush(product);
        return MapperUtility.convert(product , ProductDto.class);

    }

    @Override
    public  ProductDto findById(Long id) {
        log.info("Inside @class ProductServiceImpl @method findById");
        if(id == null)
        {
            throw new IllegalCallerException("Id cant be null");
        }
        Product product = this.productRepository.findById(id).orElseThrow(() -> new RuntimeException("Can not find customer by id"));
        return MapperUtility.convert(product,ProductDto.class);
    }

    @Override
    public @Nullable List<ProductDto> findAll() {
        log.info("Inside @class ProductServiceImpl @method findAll");
        List<Product> all = this.productRepository.findAll();
        return all.stream().map( product -> {
            return MapperUtility.convert(product, ProductDto.class);
        }).toList();
    }

    @Override
    public ProductDto update(Long id, ProductDto productDto) {
        log.info("Inside @class ProductServiceImpl @method update");
        if(id == null)
        {
            throw new IllegalCallerException("Id cant be null");
        }
        Product product = this.productRepository.findById(id).orElseThrow(() -> new RuntimeException("Can not find customer by id"));
        product.setProductName(productDto.getProductName());
        product.setColor(productDto.getColor());
        product.setSize(product.getSize());
        product = this.productRepository.saveAndFlush(product);
        return MapperUtility.convert(product, ProductDto.class);
    }

    @Override
    public void delete(Long id) {
        log.info("Inside @class ProductServiceImpl @method delete");
        if(id == null)
        {
            throw new IllegalCallerException("Id cant be null");
        }
        Product product = this.productRepository.findById(id).orElseThrow(() -> new RuntimeException("Can not find customer by id"));
        this.productRepository.delete(product);
    }
}
