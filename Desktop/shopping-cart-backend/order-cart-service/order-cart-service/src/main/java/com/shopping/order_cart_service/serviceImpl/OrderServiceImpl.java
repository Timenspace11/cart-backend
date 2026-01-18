package com.shopping.order_cart_service.serviceImpl;

import com.shopping.order_cart_service.entity.Order;
import com.shopping.order_cart_service.entity.OrderItem;
import com.shopping.order_cart_service.model.OrderRequestDto;
import com.shopping.order_cart_service.model.OrderResponseDto;
import com.shopping.order_cart_service.model.OrderItemRequestDto;
import com.shopping.order_cart_service.model.OrderItemResponseDto;
import com.shopping.order_cart_service.repository.OrderRepo;
import com.shopping.order_cart_service.repository.OrderItemRepo;
import com.shopping.order_cart_service.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderRepo orderRepo;

    @Autowired
    private OrderItemRepo orderItemRepo;

    @Override
    public List<OrderResponseDto> getOrdersByUserId(Long userId) {
        List<Order> orders = orderRepo.findByUserId(userId);
        return orders.stream()
                .map(this::mapToResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public OrderResponseDto getOrderById(Long id) {
        Optional<Order> orderOpt = orderRepo.findById(id);
        if (orderOpt.isPresent()) {
            return mapToResponseDto(orderOpt.get());
        } else {
            throw new RuntimeException("Order not found");
        }
    }

    @Override
    public OrderResponseDto createOrder(OrderRequestDto orderRequest) {
        Order order = new Order();
        order.setUserId(orderRequest.getUserId());
        order.setTotalAmount(orderRequest.getTotalAmount());
        order.setOrderDate(LocalDateTime.now());
        List<OrderItem> items = orderRequest.getItems().stream()
                .map(this::mapToOrderItem)
                .collect(Collectors.toList());
        items.forEach(item -> item.setOrder(order));
        order.setItems(items);
        order = orderRepo.save(order);
        return mapToResponseDto(order);
    }

    @Override
    public OrderResponseDto updateOrder(Long id, OrderRequestDto orderRequest) {
        Optional<Order> orderOpt = orderRepo.findById(id);
        if (orderOpt.isPresent()) {
            Order order = orderOpt.get();
            order.setUserId(orderRequest.getUserId());
            order.setTotalAmount(orderRequest.getTotalAmount());
            // Update items: replace all
            order.getItems().clear();
            List<OrderItem> items = orderRequest.getItems().stream()
                    .map(this::mapToOrderItem)
                    .collect(Collectors.toList());
            items.forEach(item -> item.setOrder(order));
            order.setItems(items);
            order = orderRepo.save(order);
            return mapToResponseDto(order);
        } else {
            throw new RuntimeException("Order not found");
        }
    }

    @Override
    public void deleteOrder(Long id) {
        orderRepo.deleteById(id);
    }

    private OrderResponseDto mapToResponseDto(Order order) {
        OrderResponseDto dto = new OrderResponseDto();
        dto.setId(order.getId());
        dto.setUserId(order.getUserId());
        dto.setOrderDate(order.getOrderDate());
        dto.setTotalAmount(order.getTotalAmount());
        dto.setItems(order.getItems().stream()
                .map(this::mapToOrderItemResponseDto)
                .collect(Collectors.toList()));
        return dto;
    }

    private OrderItemResponseDto mapToOrderItemResponseDto(OrderItem item) {
        OrderItemResponseDto dto = new OrderItemResponseDto();
        dto.setId(item.getId());
        dto.setProductId(item.getProductId());
        dto.setQuantity(item.getQuantity());
        dto.setPrice(item.getPrice());
        return dto;
    }

    private OrderItem mapToOrderItem(OrderItemRequestDto dto) {
        OrderItem item = new OrderItem();
        item.setProductId(dto.getProductId());
        item.setQuantity(dto.getQuantity());
        item.setPrice(dto.getPrice());
        return item;
    }
}