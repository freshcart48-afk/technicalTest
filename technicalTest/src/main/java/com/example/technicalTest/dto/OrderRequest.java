package com.example.technicalTest.dto;

import java.util.List;

import com.example.technicalTest.entity.OrderHeader;
import com.example.technicalTest.entity.OrderItem;

import lombok.Data;

@Data
public class OrderRequest {
    private OrderHeader order;
    private List<OrderItem> items;
}
