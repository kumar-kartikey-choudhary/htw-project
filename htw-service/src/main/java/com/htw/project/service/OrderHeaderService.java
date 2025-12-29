package com.htw.project.service;

import com.htw.project.dto.OrderHeaderDto;
import org.jspecify.annotations.Nullable;
import org.springframework.http.HttpStatusCode;

import java.util.List;

public interface OrderHeaderService {
    OrderHeaderDto add(OrderHeaderDto orderHeaderDto);

    @Nullable OrderHeaderDto findById(Long id);

    @Nullable List<OrderHeaderDto> findAll();

    @Nullable OrderHeaderDto update(Long id, OrderHeaderDto orderHeaderDto);

    void delete(Long id);
}
