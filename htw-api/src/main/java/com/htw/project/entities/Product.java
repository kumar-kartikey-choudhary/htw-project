package com.htw.project.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "product")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PRODUCT_ID")
    private Long productId;

    @Column(name = "PRODUCT_NAME", columnDefinition = "VARCHAR(50) NOT NULL", nullable = false)
    private String productName;

    @Column(name = "PRODUCT_COLOR" , columnDefinition = "VARCHAR(20) NOT NULL" , nullable = false)
    private String color;

    @Column(name = "PRODUCT_SIZE" ,columnDefinition = "VARCHAR(20) NOT NULL" , nullable = false)
    private String size;
}

