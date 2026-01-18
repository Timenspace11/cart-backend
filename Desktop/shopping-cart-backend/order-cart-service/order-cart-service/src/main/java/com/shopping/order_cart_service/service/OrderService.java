package com.shopping.order_cart_service.service;

import com.shopping.order_cart_service.model.OrderRequestDto;
import com.shopping.order_cart_service.model.OrderResponseDto;

import java.util.List;

public interface OrderService {

    List<OrderResponseDto> getOrdersByUserId(Long userId);

    OrderResponseDto getOrderById(Long id);

    OrderResponseDto createOrder(OrderRequestDto orderRequest);

    OrderResponseDto updateOrder(Long id, OrderRequestDto orderRequest);

    void deleteOrder(Long id);
}