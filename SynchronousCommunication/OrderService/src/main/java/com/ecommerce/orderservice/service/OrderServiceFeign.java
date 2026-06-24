package com.ecommerce.orderservice.service;

import org.springframework.stereotype.Service;

import com.ecommerce.orderservice.dto.Order;
import com.ecommerce.orderservice.dto.Product;
import com.ecommerce.orderservice.fien.ProductClient;

@Service
public class OrderServiceFeign {

    private final ProductClient productClient;

    public OrderServiceFeign(ProductClient productClient) {
        this.productClient = productClient;
    }

    public Order placeOrder(Long productId, int quantity) {
        Product product = productClient.getProduct(productId);
        if (product == null || product.getStockQuantity() < quantity) {
            throw new RuntimeException("Insufficient stock");
        }

        productClient.reduceStock(productId, quantity);
        return new Order(productId, quantity, product.getPrice() * quantity);
    }
    
}
