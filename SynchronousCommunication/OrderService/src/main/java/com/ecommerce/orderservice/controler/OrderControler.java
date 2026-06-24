package com.ecommerce.orderservice.controler;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.orderservice.dto.Order;
import com.ecommerce.orderservice.service.OrderService;
import com.ecommerce.orderservice.service.OrderServiceFeign;
import com.ecommerce.orderservice.service.OrderServiceWebClient;


@RestController
@RequestMapping("/orders")
public class OrderControler {
    
    private OrderService orderService;
    private OrderServiceWebClient orderServiceWebClient;
    private OrderServiceFeign orderServiceFeign;

    public OrderControler(OrderService orderService, OrderServiceWebClient orderServiceWebClient, OrderServiceFeign orderServiceFeign) {
        this.orderService = orderService;
        this.orderServiceWebClient = orderServiceWebClient;
        this.orderServiceFeign = orderServiceFeign;
    }

    @PutMapping("/{productId}/place1")
    public Order placeOrder1(@PathVariable Long productId, @RequestParam int quantity) {
        return orderService.placeOrder(productId, quantity);
    }

    @PutMapping("/{productId}/place2")
    public Order placeOrder2(@PathVariable Long productId, @RequestParam int quantity) {
        return orderServiceWebClient.placeOrder(productId, quantity);
    }

    @PutMapping("/{productId}/place3")
    public Order placeOrder3(@PathVariable Long productId, @RequestParam int quantity) {
        return orderServiceFeign.placeOrder(productId, quantity);
    }
}
