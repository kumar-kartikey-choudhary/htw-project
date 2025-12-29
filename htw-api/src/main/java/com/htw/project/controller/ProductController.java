package com.htw.project.controller;

import com.htw.project.dto.ProductDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public interface ProductController {
    @PostMapping()
    ResponseEntity<ProductDto> add(@RequestBody ProductDto productDto);


    @GetMapping(path =  "{id}")
    ResponseEntity<ProductDto> findById(@PathVariable(name = "id") Long id);

    @GetMapping
    ResponseEntity<List<ProductDto>> findAll();

    @PutMapping(path = "{id}")
    ResponseEntity<ProductDto> update(@PathVariable(name = "id") Long id, @RequestBody ProductDto productDto);


    @DeleteMapping(path = "{id}")
    void delete(@PathVariable(name = "id") Long id);
}

