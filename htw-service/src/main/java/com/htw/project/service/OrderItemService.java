package com.htw.project.service;

import com.htw.project.dto.OrderItemDto;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface OrderItemService {
    OrderItemDto add(OrderItemDto orderItemDto);

    @Nullable OrderItemDto findById(Long id);

    @Nullable List<OrderItemDto> findAll();

    @Nullable OrderItemDto update(Long id, OrderItemDto orderItemDto);

    void delete(Long id);

    @Nullable OrderItemDto addItem(Long id, OrderItemDto dto);

    @Nullable OrderItemDto updateItem(Long id, OrderItemDto dto, long seqId);

    void deleteItem(Long id, OrderItemDto dto, long seqId);
}
