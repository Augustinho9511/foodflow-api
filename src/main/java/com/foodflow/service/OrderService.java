package com.foodflow.service;

import com.foodflow.exception.BusinessException;
import com.foodflow.model.entity.Order;
import com.foodflow.model.entity.OrderItem;
import com.foodflow.model.entity.Product;
import com.foodflow.model.entity.User;
import com.foodflow.model.enums.OrderStatus;
import com.foodflow.repository.OrderRepository;
import com.foodflow.repository.ProductRepository;
import com.foodflow.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public OrderService(OrderRepository orderRepository, UserRepository userRepository, ProductRepository productRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public Order createOrder(Order order) {
        User user = userRepository.findById(order.getUser().getId())
                .orElseThrow(() -> new BusinessException("User not found with ID: " + order.getUser().getId()));

        order.setUser(user);
        order.setStatus(OrderStatus.PENDING);

        BigDecimal totalAmount = BigDecimal.ZERO;

        if (order.getItems() != null && !order.getItems().isEmpty()) {
            for (OrderItem item : order.getItems()) {
                Product product = productRepository.findById(item.getProduct().getId())
                        .orElseThrow(() -> new BusinessException("Product not found with ID: " + item.getProduct().getId()));

                item.setProduct(product);
                item.setPrice(product.getPrice());
                item.setOrder(order);

                BigDecimal itemTotal = product.getPrice().multiply(BigDecimal.valueOf(item.getQuantity()));
                totalAmount = totalAmount.add(itemTotal);
            }
        } else {
            throw new BusinessException("An order must contain at least one item.");
        }

        order.setTotalAmount(totalAmount);

        return orderRepository.save(order);
    }

    public Order findOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Order not found with ID: " + id));
    }

    public List<Order> findOrdersByUserId(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new BusinessException("User not found with ID: " + userId);
        }
        return orderRepository.findByUserId(userId);
    }

    public Order updateOrderStatus(Long id, OrderStatus orderStatus) {
        Order order = findOrderById(id);
        order.setStatus(orderStatus);
        return orderRepository.save(order);
    }
}