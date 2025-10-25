package com.itam.orderprocessing.service;

import com.itam.orderprocessing.domain.OrderEntity;
import com.itam.orderprocessing.domain.OrderItem;
import com.itam.orderprocessing.domain.OrderStatus;
import com.itam.orderprocessing.dto.OrderRequest;
import com.itam.orderprocessing.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {
    private final OrderRepository repo;

    public OrderService(OrderRepository repo) {
        this.repo = repo;
    }

    @Transactional
    public OrderEntity createOrder(OrderRequest request) {

        OrderEntity order = new OrderEntity();
        order.setCreatedAt(Instant.now());
        order.setStatus(OrderStatus.PENDING);

        List<OrderItem> items = request.getItems().stream()
                .map(i -> new OrderItem(i.getSku(), i.getName(), i.getQuantity(), i.getPrice()))
                .toList();

        items.forEach(order::addItem);

        repo.save(order);

        return repo.save(order);
    }

    public OrderEntity getOrder(Long id) {
        return repo.findById(id).orElseThrow(() -> new IllegalArgumentException("Order not found: " + id));
    }

    public List<OrderEntity> listOrders(OrderStatus status) {
        if (status == null) {
            return repo.findAll();
        } else {
            return repo.findByStatus(status);
        }
    }

    @Transactional
    public OrderEntity updateStatus(Long id, OrderStatus newStatus) {
        OrderEntity order = getOrder(id);
        order.setStatus(newStatus);
        return repo.save(order);
    }

    @Transactional
    public OrderEntity cancelOrder(Long id) {
        OrderEntity order = getOrder(id);
        if (order.getStatus() != OrderStatus.PENDING) {
            throw new IllegalStateException("Can only cancel when status is PENDING");
        }
        order.setStatus(OrderStatus.CANCELLED);
        return repo.save(order);
    }

    @Transactional
    public int promotePendingToProcessing() {
        List<OrderEntity> pending = repo.findByStatus(OrderStatus.PENDING);
        pending.forEach(o -> o.setStatus(OrderStatus.PROCESSING));
        repo.saveAll(pending);
        return pending.size();
    }
}
