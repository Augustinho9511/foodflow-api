package com.foodflow.service;

import com.foodflow.dto.order.OrderItemRequestDTO;
import com.foodflow.dto.order.OrderRequestDTO;
import com.foodflow.dto.order.OrderResponseDTO;
import com.foodflow.exception.BusinessException;
import com.foodflow.model.entity.Order;
import com.foodflow.model.entity.Product;
import com.foodflow.model.entity.User;
import com.foodflow.model.enums.OrderStatus;
import com.foodflow.repository.OrderItemRepository;
import com.foodflow.repository.OrderRepository;
import com.foodflow.repository.ProductRepository;
import com.foodflow.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private OrderItemRepository orderItemRepository;

    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private OrderService orderService;

    @Test
    void shouldReturnActiveOrdersWhenUserExists() {
        Long userId = 1L;
        when(userRepository.existsById(userId)).thenReturn(true);

        Order mockOrder = new Order();
        mockOrder.setId(100L);
        mockOrder.setStatus(OrderStatus.PENDING);

        when(orderRepository.findByUserIdAndStatusIn(eq(userId), anyList()))
                .thenReturn(List.of(mockOrder));

        List<OrderResponseDTO> result = orderService.findActiveOrdersByUserId(userId);

        assertNotNull(result);
        assertEquals(1, result.size());

        verify(userRepository, times(1)).existsById(userId);
        verify(orderRepository, times(1)).findByUserIdAndStatusIn(eq(userId), anyList());
    }

    @Test
    void shouldThrowExceptionWhenUserNotFound() {
        Long userId = 99L;
        when(userRepository.existsById(userId)).thenReturn(false);

        BusinessException exception = assertThrows(BusinessException.class, () -> {
            orderService.findActiveOrdersByUserId(userId);
        });

        assertEquals("User not found with ID: " + userId, exception.getMessage());
        verify(orderRepository, never()).findByUserIdAndStatusIn(anyLong(), anyList());
    }

    @Test
    void shouldCancelOrderSuccessfully() {
        Long orderId = 1L;
        Order mockOrder = new Order();
        mockOrder.setId(orderId);
        mockOrder.setStatus(OrderStatus.PENDING);

        when(orderRepository.findById(orderId)).thenReturn(Optional.of(mockOrder));
        when(orderRepository.save(any(Order.class))).thenReturn(mockOrder);

        orderService.cancelOrder(orderId);

        assertEquals(OrderStatus.CANCELLED, mockOrder.getStatus());
        verify(orderRepository, times(1)).findById(orderId);
        verify(orderRepository, times(1)).save(mockOrder);
    }
}