package com.htw.project.controller;


import com.htw.project.dto.CustomerDto;
import jakarta.persistence.GeneratedValue;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public interface CustomerController {

    @PostMapping
    ResponseEntity<CustomerDto> add(@RequestBody CustomerDto customerDto);

    @GetMapping(path =  "{id}")
    ResponseEntity<CustomerDto> findById(@PathVariable(name = "id") Long id);

    @GetMapping
    ResponseEntity<List<CustomerDto>> findAll();

    @PutMapping(path = "{id}")
    ResponseEntity<CustomerDto> update(@PathVariable(name = "id") Long id, @RequestBody CustomerDto customerDto);


    @DeleteMapping(path = "{id}")
    void delete(@PathVariable(name = "id") Long id);
}
