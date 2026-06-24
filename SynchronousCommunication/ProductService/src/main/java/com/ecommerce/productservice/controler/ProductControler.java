package com.ecommerce.productservice.controler;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.productservice.dto.Product;

@RestController
@RequestMapping("/products")
class ProductControler {

   @GetMapping("/{id}")
   public ResponseEntity<Product> getProduct(@PathVariable Long id) {
       Product product = new Product(id, "Laptop", 999.99, 50);
       return ResponseEntity.ok(product);
   }

   @PutMapping("/{id}/stock")
    public ResponseEntity<Void> reduceStock(
            @PathVariable Long id,
            @RequestParam int quantity) {
        System.out.println("Reduced stock for product " + id + " by " + quantity);
        return ResponseEntity.ok().build();
    }
}