package com.htw.project.service.impl;

import com.htw.project.dto.OrderHeaderDto;
import com.htw.project.entities.ContactMech;
import com.htw.project.entities.Customer;
import com.htw.project.entities.OrderHeader;
import com.htw.project.repository.ContactMechRepository;
import com.htw.project.repository.CustomerRepository;
import com.htw.project.repository.OrderHeaderRepository;
import com.htw.project.service.OrderHeaderService;
import com.htw.project.utility.MapperUtility;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Slf4j
public class OrderHeaderServiceImpl implements OrderHeaderService {


    private final OrderHeaderRepository orderHeaderRepository;
    private final ContactMechRepository contactMechRepository;
    private final CustomerRepository customerRepository;


    @Autowired
    public OrderHeaderServiceImpl(OrderHeaderRepository orderHeaderRepository,
                                  ContactMechRepository contactMechRepository,
                                  CustomerRepository customerRepository)
    {
        this.contactMechRepository = contactMechRepository;
        this.orderHeaderRepository = orderHeaderRepository;
        this.customerRepository = customerRepository;
    }


    @Override
    public OrderHeaderDto add(OrderHeaderDto orderHeaderDto) {
        log.info("Inside @class OrderHeaderServiceImpl @method add");
        OrderHeader order = MapperUtility.convert(orderHeaderDto, OrderHeader.class);
        Customer customer = customerRepository.findById(
                orderHeaderDto.getCustomer().getCustomerId()
        ).orElseThrow(() -> new RuntimeException("Customer not found"));
        order.setCustomer(customer);

        ContactMech shipping = contactMechRepository.findById(
                orderHeaderDto.getShippingContact().getContactMechId()
        ).orElseThrow(() -> new RuntimeException("Shipping contact not found"));
        order.setShippingContact(shipping);

        ContactMech billing = contactMechRepository.findById(
                orderHeaderDto.getBillingContact().getContactMechId()
        ).orElseThrow(() -> new RuntimeException("Billing contact not found"));
        order.setBillingContact(billing);

        OrderHeader savedOrder = orderHeaderRepository.save(order);

        return MapperUtility.convert(savedOrder, OrderHeaderDto.class);
    }

    @Override
    public @Nullable OrderHeaderDto findById(Long id) {
        log.info("Inside @class OrderHeaderServiceImpl @method findById");
        OrderHeader orderHeader = orderHeaderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        return MapperUtility.convert(orderHeader, OrderHeaderDto.class);
    }

    @Override
    public @Nullable List<OrderHeaderDto> findAll() {
        log.info("Inside @class OrderHeaderServiceImpl @method findAll");
        return orderHeaderRepository.findAll()
                .stream()
                .map(order -> MapperUtility.convert(order, OrderHeaderDto.class))
                .toList();
    }

    @Override
    public @Nullable OrderHeaderDto update(Long id, OrderHeaderDto orderHeaderDto) {
        log.info("Inside @class OrderHeaderServiceImpl @method update");
        OrderHeader order = orderHeaderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setOrderDate(orderHeaderDto.getOrderDate());

        Customer customer = customerRepository.findById(
                orderHeaderDto.getCustomer().getCustomerId()
        ).orElseThrow(() -> new RuntimeException("Customer not found"));
        order.setCustomer(customer);


        ContactMech shipping = contactMechRepository.findById(
                orderHeaderDto.getShippingContact().getContactMechId()
        ).orElseThrow(() -> new RuntimeException("Shipping contact not found"));
        order.setShippingContact(shipping);


        ContactMech billing = contactMechRepository.findById(
                orderHeaderDto.getBillingContact().getContactMechId()
        ).orElseThrow(() -> new RuntimeException("Billing contact not found"));
        order.setBillingContact(billing);

        order = orderHeaderRepository.saveAndFlush(order);

        return MapperUtility.convert(order, OrderHeaderDto.class);
    }

    @Override
    public void delete(Long id) {
        log.info("Inside @class OrderHeaderServiceImpl @method delete");
        OrderHeader orderHeader = orderHeaderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));
        this.orderHeaderRepository.delete(orderHeader);
    }
}
