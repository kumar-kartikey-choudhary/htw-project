package com.htw.project.controller;

import com.htw.project.dto.OrderItemDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public interface OrderItemController {

    @PostMapping()
    ResponseEntity<OrderItemDto> add(@RequestBody OrderItemDto orderItemDto);


    @GetMapping(path =  "{id}")
    ResponseEntity<OrderItemDto> findById(@PathVariable(name = "id") Long id);

    @GetMapping(path = "")
    ResponseEntity<List<OrderItemDto>> findAll();

    @PutMapping(path = "{id}")
    ResponseEntity<OrderItemDto> update(@PathVariable(name = "id") Long id, @RequestBody OrderItemDto orderItemDto);

    @DeleteMapping(path = "{id}")
    void delete(@PathVariable(name = "id") Long id);

    @GetMapping(path = "{id}/items")
    ResponseEntity<OrderItemDto> addItem(@PathVariable(name = "id") Long id , OrderItemDto dto);

    @PutMapping(path = "{id}/items/{seqid}")
    ResponseEntity<OrderItemDto> updateItem(@PathVariable(name = "id")Long id , OrderItemDto dto , @PathVariable(name = "seqd") long seqId);

    @DeleteMapping(path = "{id}/items/{seqid}")
    void deleteItem(@PathVariable(name = "id")Long id , OrderItemDto dto , @PathVariable(name = "seqd") long seqId);

}
