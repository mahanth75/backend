package com.handloom.handloombackend.repository;

import com.handloom.handloombackend.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}