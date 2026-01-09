package com.example.technicalTest.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.technicalTest.entity.OrderHeader;

public interface OrderHeaderRepository extends JpaRepository<OrderHeader, Integer> {}
