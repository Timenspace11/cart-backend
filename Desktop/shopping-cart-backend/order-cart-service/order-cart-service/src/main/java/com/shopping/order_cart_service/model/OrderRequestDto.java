package com.shopping.order_cart_service.model;

import lombok.Data;
import java.util.List;

@Data
public class OrderRequestDto {
    private Long userId;
    private Double totalAmount;
    private List<OrderItemRequestDto> items;
}