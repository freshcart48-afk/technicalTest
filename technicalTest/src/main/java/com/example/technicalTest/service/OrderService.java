package com.example.technicalTest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.technicalTest.entity.OrderHeader;
import com.example.technicalTest.entity.OrderItem;
import com.example.technicalTest.repo.OrderHeaderRepository;
import com.example.technicalTest.repo.OrderItemRepository;

@Service
public class OrderService {

    @Autowired
    private OrderHeaderRepository orderRepo;

    @Autowired
    private OrderItemRepository itemRepo;

    public OrderHeader createOrder(OrderHeader order, List<OrderItem> items) {
        OrderHeader savedOrder = orderRepo.save(order);
        for (OrderItem item : items) {
            item.setOrderId(savedOrder.getOrderId());
            itemRepo.save(item);
        }
        return savedOrder;
    }

    public OrderHeader getOrder(Integer orderId) {
        return orderRepo.findById(orderId)
                .orElseThrow(() -> new RuntimeException("Order not found"));
    }
    
    public void updateOrder(Integer id, OrderHeader updatedOrder) {
        OrderHeader order = orderRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Order not found"));

        order.setShippingContactMechId(updatedOrder.getShippingContactMechId());
        order.setBillingContactMechId(updatedOrder.getBillingContactMechId());

        orderRepo.save(order);
    }


    public void deleteOrder(Integer orderId) {
        itemRepo.findByOrderId(orderId).forEach(itemRepo::delete);
        orderRepo.deleteById(orderId);
    }
}
