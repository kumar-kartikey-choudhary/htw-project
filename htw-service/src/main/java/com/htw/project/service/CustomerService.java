package com.htw.project.service;

import com.htw.project.dto.CustomerDto;
import org.jspecify.annotations.Nullable;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface CustomerService {
    CustomerDto add(CustomerDto customerDto);

    CustomerDto findById(Long id);

    List<CustomerDto> findAll();

    CustomerDto update(Long id, CustomerDto customerDto);

    void delete(Long id);
}
