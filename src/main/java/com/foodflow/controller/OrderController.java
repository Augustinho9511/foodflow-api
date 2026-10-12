package com.foodflow.controller;


import com.foodflow.model.entity.Order;
import com.foodflow.model.enums.OrderStatus;
import com.foodflow.service.OrderService;
import com.foodflow.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<Order> createOrder(@Valid @RequestBody Order order) {
        Order newOrder = orderService.createOrder(order);
        return ResponseEntity.ok().body(newOrder);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> findOrderById(@PathVariable Long id) {
        Order order = orderService.findOrderById(id);
        return ResponseEntity.ok(order);
    }


    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Order>> findOrdersByUserId(@PathVariable Long userId) {
        List<Order> userOrders = orderService.findOrdersByUserId(userId);
        return ResponseEntity.ok(userOrders);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Order> updateOrderStatus(@PathVariable Long id, @RequestParam OrderStatus orderStatus) {
        Order updateOrder = orderService.updateOrderStatus(id, orderStatus);
        return ResponseEntity.ok(updateOrder);
    }
}
