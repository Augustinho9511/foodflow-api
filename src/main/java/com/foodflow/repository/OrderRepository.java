package com.foodflow.repository;

import com.foodflow.model.entity.Order;
import com.foodflow.model.enums.OrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserId(Long userId);

    List<Order> findByUserIdAndStatusIn(Long userId, List<OrderStatus> statuses);
}
