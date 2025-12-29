package com.htw.project.controller;

import com.htw.project.dto.OrderHeaderDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public interface OrderHeaderController {
    @PostMapping()
    ResponseEntity<OrderHeaderDto> add(@RequestBody OrderHeaderDto orderHeaderDto);


    @GetMapping(path =  "{id}")
    ResponseEntity<OrderHeaderDto> findById(@PathVariable(name = "id") Long id);

    @GetMapping
    ResponseEntity<List<OrderHeaderDto>> findAll();

    @PutMapping(path = "{id}")
    ResponseEntity<OrderHeaderDto> update(@PathVariable(name = "id") Long id, @RequestBody OrderHeaderDto orderHeaderDto);


    @DeleteMapping(path = "{id}")
    void delete(@PathVariable(name = "id") Long id);
}

    
