package com.shopping.order_cart_service.model;

import lombok.Data;
import java.util.List;

@Data
public class CartRequestDto {
    private Long userId;
    private List<CartItemRequestDto> items;
}