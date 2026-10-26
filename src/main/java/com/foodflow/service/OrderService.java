package com.foodflow.service;

import com.foodflow.dto.order.OrderItemResponseDTO;
import com.foodflow.dto.order.OrderRequestDTO;
import com.foodflow.dto.order.OrderResponseDTO;
import com.foodflow.exception.BusinessException;
import com.foodflow.model.entity.Order;
import com.foodflow.model.entity.OrderItem;
import com.foodflow.model.entity.Product;
import com.foodflow.model.entity.User;
import com.foodflow.model.enums.OrderStatus;
import com.foodflow.repository.OrderItemRepository;
import com.foodflow.repository.OrderRepository;
import com.foodflow.repository.ProductRepository;
import com.foodflow.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final OrderItemRepository orderItemRepository;

    public OrderService(OrderRepository orderRepository,
                        UserRepository userRepository,
                        ProductRepository productRepository,
                        OrderItemRepository orderItemRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
        this.orderItemRepository = orderItemRepository;
    }

    @Transactional
    public OrderResponseDTO createOrder(OrderRequestDTO requestDTO) {
        User user = userRepository.findById(requestDTO.getUserId())
                .orElseThrow(() -> new BusinessException("User not found with ID: " + requestDTO.getUserId()));

        if (requestDTO.getItems() == null || requestDTO.getItems().isEmpty()) {
            throw new BusinessException("An order must contain at least one item.");
        }

        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.PENDING);
        order.setCreatedAt(LocalDateTime.now());
        order.setDeliveryFee(BigDecimal.ZERO);
        order.setTotalAmount(BigDecimal.ZERO);

        Order savedOrder = orderRepository.save(order);

        BigDecimal totalAmount = BigDecimal.ZERO;
        List<OrderItem> savedOrderItems = new ArrayList<>();
        for (var itemDTO : requestDTO.getItems()) {
            Product product = productRepository.findById(itemDTO.getProductId())
                    .orElseThrow(() -> new BusinessException("Product not found with ID: " + itemDTO.getProductId()));

            BigDecimal unitPrice = product.getPrice();
            BigDecimal subtotal = unitPrice.multiply(BigDecimal.valueOf(itemDTO.getQuantity()));

            OrderItem item = new OrderItem();
            item.setOrder(savedOrder);
            item.setProduct(product);
            item.setQuantity(itemDTO.getQuantity());
            item.setUnitPrice(unitPrice);
            item.setPrice(unitPrice);
            item.setSubtotal(subtotal);
            OrderItem savedItem = orderItemRepository.save(item);
            savedOrderItems.add(savedItem);

            totalAmount = totalAmount.add(subtotal);
        }

        savedOrder.setTotalAmount(totalAmount);
        savedOrder.setItems(savedOrderItems);

        Order finalSavedOrder = orderRepository.save(savedOrder);

        return toResponseDTO(finalSavedOrder);
    }

    public OrderResponseDTO findOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Order not found with ID: " + id));
        return toResponseDTO(order);
    }

    public List<OrderResponseDTO> findOrdersByUserId(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new BusinessException("User not found with ID: " + userId);
        }
        return orderRepository.findByUserId(userId).stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }

    public OrderResponseDTO updateOrderStatus(Long id, OrderStatus newStatus) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Order not found with ID: " + id));

        if (order.getStatus() == OrderStatus.DELIVERED || order.getStatus() == OrderStatus.CANCELLED) {
            throw new BusinessException("Cannot modify an order that is already " + order.getStatus());
        }

        order.setStatus(newStatus);
        Order updatedOrder = orderRepository.save(order);

        return toResponseDTO(updatedOrder);
    }

    public OrderResponseDTO cancelOrder(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new BusinessException("Order not found with ID: " + id));

        if (order.getStatus() == OrderStatus.OUT_FOR_DELIVERY || order.getStatus() == OrderStatus.DELIVERED) {
            throw new BusinessException("Cannot cancel an order that is already out for delivery or delivered.");
        }

        order.setStatus(OrderStatus.CANCELLED);
        Order updatedOrder = orderRepository.save(order);

        return toResponseDTO(updatedOrder);
    }

    private OrderResponseDTO toResponseDTO(Order order) {
        OrderResponseDTO dto = new OrderResponseDTO();
        dto.setId(order.getId());
        dto.setUserName(order.getUser() != null ? order.getUser().getName() : null);
        dto.setStatus(order.getStatus());
        dto.setTotalAmount(order.getTotalAmount());
        dto.setDeliveryFee(order.getDeliveryFee());
        dto.setCreatedAt(order.getCreatedAt());

        if (order.getItems() != null) {
            List<OrderItemResponseDTO> itemDTOs = order.getItems().stream().map(item -> {
                OrderItemResponseDTO itemDTO = new OrderItemResponseDTO();
                itemDTO.setId(item.getId());
                itemDTO.setProductName(item.getProduct() != null ? item.getProduct().getName() : null);
                itemDTO.setQuantity(item.getQuantity());
                itemDTO.setUnitPrice(item.getUnitPrice());
                itemDTO.setSubtotal(item.getSubtotal());
                return itemDTO;
            }).collect(Collectors.toList());

            dto.setItems(itemDTOs);
        }

        return dto;
    }

    public List<OrderResponseDTO> findActiveOrdersByUserId(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new BusinessException("User not found with ID: " + userId);
        }

        List<OrderStatus> activeStatuses = List.of(
            OrderStatus.PENDING,
            OrderStatus.IN_PREPARATION,
            OrderStatus.OUT_FOR_DELIVERY
        );

        return orderRepository.findByUserIdAndStatusIn(userId, activeStatuses).stream()
                .map(this::toResponseDTO)
                .collect(Collectors.toList());
    }
}