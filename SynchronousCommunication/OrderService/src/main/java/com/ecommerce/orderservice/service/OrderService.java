package com.ecommerce.orderservice.service;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.ecommerce.orderservice.dto.Order;
import com.ecommerce.orderservice.dto.Product;

@Service
public class OrderService {

   public final RestTemplate restTemplate;

    public final String PRODUCT_SERVICE_URL = "http://localhost:8081/products";

    public OrderService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Order placeOrder(Long productId, int quantity) {
        Product product = restTemplate.getForObject(PRODUCT_SERVICE_URL + "/" + productId, Product.class);
        if (product == null || product.getStockQuantity() < quantity) {
            throw new RuntimeException("Insufficient stock");
        }

        restTemplate.put(PRODUCT_SERVICE_URL + "/" + productId + "/stock?quantity=" + quantity, null);
        return new Order(productId, quantity, product.getPrice() * quantity);
    }
}
