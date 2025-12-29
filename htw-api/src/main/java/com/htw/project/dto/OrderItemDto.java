package com.htw.project.dto;

import com.htw.project.entities.OrderHeader;
import com.htw.project.entities.Product;
import lombok.Data;

@Data
public class OrderItemDto {

   private Long orderItemSeqId;
   private OrderHeader order;
   private Product product;
    private Integer quantity;
    private String status;
}
