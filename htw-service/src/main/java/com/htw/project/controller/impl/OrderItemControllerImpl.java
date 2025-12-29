package com.htw.project.controller.impl;

import com.htw.project.controller.OrderItemController;
import com.htw.project.dto.OrderItemDto;
import com.htw.project.service.OrderItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Primary
@RequestMapping(path = "orderItems")
public class OrderItemControllerImpl implements OrderItemController {

    private final OrderItemService orderItemService;


    @Autowired
    public OrderItemControllerImpl(OrderItemService orderItemService)
    {
        this.orderItemService = orderItemService;
    }

    @Override
    public ResponseEntity<OrderItemDto> add(OrderItemDto orderItemDto) {
        return new ResponseEntity<>(this.orderItemService.add(orderItemDto), HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<OrderItemDto> findById(Long id) {
        return ResponseEntity.ok(this.orderItemService.findById(id));
    }

    @Override
    public ResponseEntity<List<OrderItemDto>> findAll() {
        return ResponseEntity.ok(this.orderItemService.findAll());
    }

    @Override
    public ResponseEntity<OrderItemDto> update(Long id, OrderItemDto orderItemDto) {
        return ResponseEntity.ok(this.orderItemService.update(id,orderItemDto));
    }

    @Override
    public void delete(Long id) {
        this.orderItemService.delete(id);
    }

    @Override
    public ResponseEntity<OrderItemDto> addItem(Long id, OrderItemDto dto) {
        return ResponseEntity.ok(this.orderItemService.addItem(id,dto));
    }

    @Override
    public ResponseEntity<OrderItemDto> updateItem(Long id, OrderItemDto dto, long seqId) {
        return ResponseEntity.ok(this.orderItemService.updateItem(id,dto,seqId));
    }

    @Override
    public void deleteItem(Long id, OrderItemDto dto, long seqId) {
        this.orderItemService.deleteItem(id,dto,seqId);
    }
}
