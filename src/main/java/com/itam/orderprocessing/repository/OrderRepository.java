package com.itam.orderprocessing.repository;

import com.itam.orderprocessing.domain.OrderEntity;
import com.itam.orderprocessing.domain.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface OrderRepository extends JpaRepository<OrderEntity, Long> {
    List<OrderEntity> findByStatus(OrderStatus status);
}
