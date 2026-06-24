package com.ecommerce.orderservice.service;

import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.ecommerce.orderservice.dto.Order;
import com.ecommerce.orderservice.dto.Product;

import reactor.core.publisher.Mono;

@Service
public class OrderServiceWebClient {

    private final String PRODUCT_SERVICE_URL = "http://localhost:8081/products";
    private final WebClient webClient;


    public OrderServiceWebClient(WebClient.Builder webClientBuilder) {
        this.webClient = webClientBuilder.baseUrl(PRODUCT_SERVICE_URL).build();
    }

    public Order placeOrder(Long productId, int quantity) {
        Product product = webClient.get()
        .uri(PRODUCT_SERVICE_URL + "/" + productId)
        .retrieve()
        .onStatus(HttpStatusCode::isError, response ->
                Mono.error(new RuntimeException("Product not found")))
            .bodyToMono(Product.class)
            .block();
        
        if(product == null || product.getStockQuantity() < quantity) {
            throw new RuntimeException("Insufficient stock");
        }
            
        webClient.put()
        .uri(PRODUCT_SERVICE_URL + "/" + productId + "/stock?quantity=" + quantity)
            .retrieve()
            .toBodilessEntity()
            .block();

         return new Order(productId, quantity, product.getPrice() * quantity);
    }
}
