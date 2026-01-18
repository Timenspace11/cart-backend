package com.shopping.order_cart_service.service;

import com.shopping.order_cart_service.model.CartRequestDto;
import com.shopping.order_cart_service.model.CartResponseDto;
import com.shopping.order_cart_service.model.CartItemRequestDto;

public interface CartService {

    CartResponseDto getCartByUserId(Long userId);

    CartResponseDto createCart(CartRequestDto cartRequest);

    CartResponseDto updateCart(Long id, CartRequestDto cartRequest);

    void deleteCart(Long id);

    CartResponseDto addItemToCart(Long cartId, CartItemRequestDto itemRequest);

    CartResponseDto updateItemInCart(Long cartId, Long itemId, CartItemRequestDto itemRequest);

    CartResponseDto removeItemFromCart(Long cartId, Long itemId);
}