package com.shopping.order_cart_service.model;

import lombok.Data;
import java.util.List;

@Data
public class CartResponseDto {
    private Long id;
    private Long userId;
    private List<CartItemResponseDto> items;
}