package com.carrykart.orderservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.carrykart.orderservice.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
