package com.htw.project.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "customer")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CUSTOMER_ID")
    private Long customerId;

    @Column(name = "CUSTOMER_FIRST_NAME", columnDefinition = "VARCHAR(20) NOT NULL", nullable = false)
    private String firstName;

    @Column(name = "CUSTOMER_LAST_NAME", columnDefinition = "VARCHAR(20) NOT NULL", nullable = false)
    private String lastName;
}

