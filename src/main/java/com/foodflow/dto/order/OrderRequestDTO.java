package com.foodflow.dto.order;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;


@Getter
@Setter
public class OrderRequestDTO {

    @NotNull(message = "User ID cannot be null")
    private Long userId;

    @NotEmpty(message = "Order must have at least one item")
    private List<OrderItemRequestDTO> items;

}
