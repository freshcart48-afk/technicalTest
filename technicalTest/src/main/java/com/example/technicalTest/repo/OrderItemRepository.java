package com.example.technicalTest.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.technicalTest.entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Integer> {
    List<OrderItem> findByOrderId(Integer orderId);
    
}