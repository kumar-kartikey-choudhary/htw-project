package com.htw.project.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "order_item")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ORDER_ITEM_SEQ_ID")
    private Long orderItemSeqId;

    @ManyToOne
    @Column(name = "ORDER" , nullable = false)
    private OrderHeader order;

    @ManyToOne
    @Column(name = "PRODUCT" , nullable = false)
    private Product product;

    @Column(name = "ORDER_ITEM_QUANTITY", columnDefinition = "INT NOT NULL", nullable = false)
    private Integer quantity;

    @Column(name = "ORDER_ITEM_STATUS", columnDefinition = "VARCHAR(20) NOT NULL", nullable = false)
    private String status;
}
