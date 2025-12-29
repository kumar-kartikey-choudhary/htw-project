package com.htw.project.controller.impl;

import com.htw.project.controller.OrderHeaderController;
import com.htw.project.dto.OrderHeaderDto;
import com.htw.project.service.OrderHeaderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Primary
@RequestMapping(path = "orders")
public class OrderHeaderControllerImpl implements OrderHeaderController {

    private final OrderHeaderService orderHeaderService;

    @Autowired
    public OrderHeaderControllerImpl(OrderHeaderService orderHeaderService)
    {
        this.orderHeaderService = orderHeaderService;
    }

    @Override
    public ResponseEntity<OrderHeaderDto> add(OrderHeaderDto orderHeaderDto) {
        return new ResponseEntity<>(this.orderHeaderService.add(orderHeaderDto), HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<OrderHeaderDto> findById(Long id) {
        return ResponseEntity.ok(this.orderHeaderService.findById(id));
    }

    @Override
    public ResponseEntity<List<OrderHeaderDto>> findAll() {
        return ResponseEntity.ok(this.orderHeaderService.findAll());
    }

    @Override
    public ResponseEntity<OrderHeaderDto> update(Long id, OrderHeaderDto orderHeaderDto) {
        return ResponseEntity.ok(this.orderHeaderService.update(id,orderHeaderDto));
    }

    @Override
    public void delete(Long id) {
        this.orderHeaderService.delete(id);
    }
}
