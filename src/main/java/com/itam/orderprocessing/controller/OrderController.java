package com.itam.orderprocessing.controller;

import com.itam.orderprocessing.domain.OrderEntity;
import com.itam.orderprocessing.domain.OrderStatus;
import com.itam.orderprocessing.dto.OrderRequest;
import com.itam.orderprocessing.dto.OrderResponse;
import com.itam.orderprocessing.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@Validated @RequestBody OrderRequest request) {
        OrderEntity entity = service.createOrder(request);
        return new ResponseEntity<>(toResponse(entity), HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponse> getOrder(@PathVariable("id") Long id) {
        OrderEntity entity = service.getOrder(id);
        return ResponseEntity.ok(toResponse(entity));
    }

    @GetMapping
    public ResponseEntity<List<OrderResponse>> listOrders(@RequestParam(name = "status",required = false) OrderStatus status) {
        List<OrderEntity> list = service.listOrders(status);
        List<OrderResponse> resp = list.stream().map(this::toResponse).collect(Collectors.toList());
        return ResponseEntity.ok(resp);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<OrderResponse> updateStatus(@PathVariable("id") Long id, @RequestParam(name = "status") OrderStatus status) {
        OrderEntity entity = service.updateStatus(id, status);
        return ResponseEntity.ok(toResponse(entity));
    }

    @PostMapping("/{id}/cancel")
    public ResponseEntity<OrderResponse> cancelOrder(@PathVariable("id") Long id) {
        OrderEntity entity = service.cancelOrder(id);
        return ResponseEntity.ok(toResponse(entity));
    }

    private OrderResponse toResponse(OrderEntity e) {
        OrderResponse r = new OrderResponse();
        r.setId(e.getId());
        r.setCreatedAt(e.getCreatedAt());
        r.setStatus(e.getStatus());
        List<OrderResponse.OrderItemResponse> items = e.getItems().stream().map(i -> {
            OrderResponse.OrderItemResponse ir = new OrderResponse.OrderItemResponse();
            ir.setId(i.getId());
            ir.setSku(i.getSku());
            ir.setName(i.getName());
            ir.setPrice(i.getPrice());
            ir.setQuantity(i.getQuantity());
            return ir;
        }).collect(Collectors.toList());
        r.setItems(items);
        return r;
    }
}
