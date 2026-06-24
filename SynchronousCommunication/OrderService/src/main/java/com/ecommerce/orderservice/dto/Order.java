package com.ecommerce.orderservice.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Order {
    private Long productId;
    private int quantity;
    private double totalPrice;
}
