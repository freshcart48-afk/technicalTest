package com.example.technicalTest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.technicalTest.dto.OrderRequest;
import com.example.technicalTest.entity.OrderHeader;
import com.example.technicalTest.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService service;

    
    @PostMapping
    public ResponseEntity<?> createOrder(@RequestBody OrderRequest request) {
        OrderHeader order = request.getOrder();
        service.createOrder(order, request.getItems());
        return ResponseEntity.status(HttpStatus.CREATED).body("Order Created");
    }
    
    	
    @GetMapping("/{id}")
    public OrderHeader getOrder(@PathVariable Integer id) {
        return service.getOrder(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateOrder(
            @PathVariable Integer id,
            @RequestBody OrderHeader updatedOrder) {

        service.updateOrder(id, updatedOrder);
        return ResponseEntity.ok("Order Updated");
    }

    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteOrder(@PathVariable Integer id) {
        service.deleteOrder(id);
        return ResponseEntity.ok("Order Deleted");
    }
}

