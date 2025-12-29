package com.htw.project.service.impl;

import com.htw.project.dto.OrderItemDto;
import com.htw.project.entities.OrderHeader;
import com.htw.project.entities.OrderItem;
import com.htw.project.entities.Product;
import com.htw.project.repository.OrderHeaderRepository;
import com.htw.project.repository.OrderItemRepository;
import com.htw.project.repository.ProductRepository;
import com.htw.project.service.OrderItemService;
import com.htw.project.utility.MapperUtility;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
@Slf4j
public class OrderItemServiceImpl implements OrderItemService {

    @Autowired
    private final OrderHeaderRepository orderRepository;
    @Autowired
    private final OrderItemRepository orderItemRepository;
    @Autowired
    private final ProductRepository productRepository;

    @Override
    public OrderItemDto add(OrderItemDto orderItemDto) {
        log.info("Inside @class OrderItemServiceImpl @method add");
        OrderItem entity = MapperUtility.convert(orderItemDto, OrderItem.class);
        entity = orderItemRepository.save(entity);

        return MapperUtility.convert(entity, OrderItemDto.class);
    }

    @Override
    public OrderItemDto findById(Long id) {
        log.info("Inside @class OrderItemServiceImpl @method findById");
        OrderItem entity = orderItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("OrderItem not found"));

        return MapperUtility.convert(entity, OrderItemDto.class);
    }

    @Override
    public List<OrderItemDto> findAll() {
        log.info("Inside @class OrderItemServiceImpl @method findAll");
        return orderItemRepository.findAll()
                .stream()
                .map(item -> MapperUtility.convert(item, OrderItemDto.class))
                .toList();
    }

    @Override
    public OrderItemDto update(Long id, OrderItemDto orderItemDto) {
        log.info("Inside @class OrderItemServiceImpl @method update");
        OrderItem entity = orderItemRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("OrderItem not found"));

        entity.setProduct(orderItemDto.getProduct());
        entity.setQuantity(orderItemDto.getQuantity());
        entity.setStatus(orderItemDto.getStatus());

        entity = orderItemRepository.saveAndFlush(entity);

        return MapperUtility.convert(entity, OrderItemDto.class);
    }

    @Override
    public void delete(Long id) {
        log.info("Inside @class OrderItemServiceImpl @method delete");
        if (!orderItemRepository.existsById(id)) {
            throw new RuntimeException("OrderItem not found");
        }
        orderItemRepository.deleteById(id);
    }


    @Override
    public @Nullable OrderItemDto addItem(Long id, OrderItemDto dto) {
        log.info("Inside @class OrderItemServiceImpl @method addItem");
         OrderHeader order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
         Product product = this.productRepository.findById(dto.getProduct().getProductId()).orElseThrow(() -> new RuntimeException("Product not found with the given id"));

        OrderItem item = MapperUtility.convert(dto, OrderItem.class);
        item.setOrder(order);
        item.setProduct(product);
        item = orderItemRepository.save(item);

        return MapperUtility.convert(item, OrderItemDto.class);
    }


    @Override
    public @Nullable OrderItemDto updateItem(Long orderId, OrderItemDto dto, long seqId) {
        log.info("Inside @class OrderItemServiceImpl @method updateItem");
        OrderItem item = orderItemRepository.findById(seqId)
                .orElseThrow(() -> new RuntimeException("OrderItem not found"));

        if (!item.getOrder().getOrderId().equals(orderId)) {
            throw new RuntimeException("OrderItem does not belong to this Order");
        }

        item.setQuantity(dto.getQuantity());
        item.setStatus(dto.getStatus());

        if (dto.getProduct() != null) {
            Product product = productRepository.findById(dto.getProduct().getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));
            item.setProduct(product);
        }
        item = orderItemRepository.saveAndFlush(item);
        return MapperUtility.convert(item, OrderItemDto.class);
    }

    // 7️⃣ Delete order item
    @Override
    public void deleteItem(Long orderId, OrderItemDto dto, long seqId) {
        log.info("Inside @class OrderItemServiceImpl @method deleteItem");
        OrderItem item = orderItemRepository.findById(seqId)
                .orElseThrow(() -> new RuntimeException("OrderItem not found"));

        if (!item.getOrder().getOrderId().equals(orderId)) {
            throw new RuntimeException("OrderItem does not belong to this Order");
        }
        this.orderItemRepository.delete(item);
        log.info("Order Item deleted successfully");
    }
}