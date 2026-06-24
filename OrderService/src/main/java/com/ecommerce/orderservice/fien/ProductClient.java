package com.ecommerce.orderservice.fien;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ecommerce.orderservice.dto.Product;

@FeignClient(name = "product-service", url = "http://localhost:8081")  
public interface ProductClient {

    @GetMapping("/products/{id}")
    Product getProduct(@PathVariable("id") Long id);

    @PutMapping("/products/{id}/stock")
    void reduceStock(@PathVariable("id") Long id, @RequestParam("quantity") int quantity);
}
