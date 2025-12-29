package com.htw.project.controller.impl;

import com.htw.project.controller.CustomerController;
import com.htw.project.dto.CustomerDto;
import com.htw.project.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@Primary
@RequestMapping(path = "customers")
public class CustomerControllerImpl implements CustomerController {

    private final CustomerService customerService;

    @Autowired
    public CustomerControllerImpl(CustomerService customerService)
    {
        this.customerService = customerService;
    }


    @Override
    public ResponseEntity<CustomerDto> add(CustomerDto customerDto) {
        return new ResponseEntity<>(this.customerService.add(customerDto), HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<CustomerDto> findById(Long id) {
        return ResponseEntity.ok(this.customerService.findById(id));
    }

    @Override
    public ResponseEntity<List<CustomerDto>> findAll() {
        return ResponseEntity.ok(this.customerService.findAll());
    }

    @Override
    public ResponseEntity<CustomerDto> update(Long id, CustomerDto customerDto) {
        return ResponseEntity.ok(this.customerService.update(id,customerDto));
    }

    @Override
    public void delete(Long id) {
        this.customerService.delete(id);
    }
}
