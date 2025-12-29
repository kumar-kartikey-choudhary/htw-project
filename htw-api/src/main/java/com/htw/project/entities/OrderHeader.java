package com.htw.project.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.ZonedDateTime;

@Entity
@Data
@Table(name = "order_header")
public class OrderHeader {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ORDER_ID")
    private Long orderId;

    @Column(name = "ORDER_DATE" , columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP", updatable = false)
    private LocalDate orderDate;

    @ManyToOne
    @Column(name = "ORDER_CUSTOMER", nullable = false)
    private Customer customer;

    @ManyToOne
    @Column(name = "ORDER_SHIPPING_CONTACT", nullable = false)
    private ContactMech shippingContact;

    @ManyToOne
    @Column(name = "ORDER_BILLING_CONTACT", nullable = false)
    private ContactMech billingContact;
}

