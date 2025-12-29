package com.htw.project.dto;

import com.htw.project.entities.ContactMech;
import com.htw.project.entities.Customer;
import lombok.Data;

import java.time.LocalDate;

@Data
public class OrderHeaderDto {

    private Long orderId;
    private LocalDate orderDate;
    private Customer customer;
    private ContactMech shippingContact;
    private ContactMech billingContact;
}

