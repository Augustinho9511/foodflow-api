package com.foodflow.controller;


import com.foodflow.dto.order.OrderRequestDTO;
import com.foodflow.dto.order.OrderResponseDTO;
import com.foodflow.model.enums.OrderStatus;
import com.foodflow.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<OrderResponseDTO> createOrder(@Valid @RequestBody OrderRequestDTO requestDTO) {
        OrderResponseDTO newOrder = orderService.createOrder(requestDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(newOrder);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderResponseDTO> findOrderById(@PathVariable Long id) {
        OrderResponseDTO order = orderService.findOrderById(id);
        return ResponseEntity.ok(order);
    }


    @GetMapping("/user/{userId}")
    public ResponseEntity<List<OrderResponseDTO>> findOrdersByUserId(@PathVariable Long userId) {
        List<OrderResponseDTO> userOrders = orderService.findOrdersByUserId(userId);
        return ResponseEntity.ok(userOrders);
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<OrderResponseDTO> updateOrderStatus(@PathVariable Long id, @Valid @RequestParam OrderStatus orderStatus) {
        OrderResponseDTO updateOrder = orderService.updateOrderStatus(id, orderStatus);
        return ResponseEntity.ok(updateOrder);
    }

    @PatchMapping("/{id}/cancel")
    public ResponseEntity<OrderResponseDTO> cancelOrder(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.cancelOrder(id));
    }

    @GetMapping("/user/{userId}/active")
    public ResponseEntity<List<OrderResponseDTO>> findActiveOrdersByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(orderService.findActiveOrdersByUserId(userId));
    }
}
