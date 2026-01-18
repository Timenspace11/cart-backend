package com.shopping.order_cart_service.serviceImpl;

import com.shopping.order_cart_service.entity.Cart;
import com.shopping.order_cart_service.entity.CartItem;
import com.shopping.order_cart_service.model.CartRequestDto;
import com.shopping.order_cart_service.model.CartResponseDto;
import com.shopping.order_cart_service.model.CartItemRequestDto;
import com.shopping.order_cart_service.model.CartItemResponseDto;
import com.shopping.order_cart_service.repository.CartRepo;
import com.shopping.order_cart_service.repository.CartItemRepo;
import com.shopping.order_cart_service.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CartServiceImpl implements CartService {

    @Autowired
    private CartRepo cartRepo;

    @Autowired
    private CartItemRepo cartItemRepo;

    @Override
    public CartResponseDto getCartByUserId(Long userId) {
        Optional<Cart> cartOpt = cartRepo.findByUserId(userId);
        if (cartOpt.isPresent()) {
            return mapToResponseDto(cartOpt.get());
        } else {
            // Create empty cart if not exists
            Cart cart = new Cart();
            cart.setUserId(userId);
            cart = cartRepo.save(cart);
            return mapToResponseDto(cart);
        }
    }

    @Override
    public CartResponseDto createCart(CartRequestDto cartRequest) {
        Cart cart = new Cart();
        cart.setUserId(cartRequest.getUserId());
        List<CartItem> items = cartRequest.getItems().stream()
                .map(this::mapToCartItem)
                .collect(Collectors.toList());
        items.forEach(item -> item.setCart(cart));
        cart.setItems(items);
        cart = cartRepo.save(cart);
        return mapToResponseDto(cart);
    }

    @Override
    public CartResponseDto updateCart(Long id, CartRequestDto cartRequest) {
        Optional<Cart> cartOpt = cartRepo.findById(id);
        if (cartOpt.isPresent()) {
            Cart cart = cartOpt.get();
            cart.setUserId(cartRequest.getUserId());
            // Update items: for simplicity, replace all
            cart.getItems().clear();
            List<CartItem> items = cartRequest.getItems().stream()
                    .map(this::mapToCartItem)
                    .collect(Collectors.toList());
            items.forEach(item -> item.setCart(cart));
            cart.setItems(items);
            cart = cartRepo.save(cart);
            return mapToResponseDto(cart);
        } else {
            throw new RuntimeException("Cart not found");
        }
    }

    @Override
    public void deleteCart(Long id) {
        cartRepo.deleteById(id);
    }

    @Override
    public CartResponseDto addItemToCart(Long cartId, CartItemRequestDto itemRequest) {
        Optional<Cart> cartOpt = cartRepo.findById(cartId);
        if (cartOpt.isPresent()) {
            Cart cart = cartOpt.get();
            CartItem item = mapToCartItem(itemRequest);
            item.setCart(cart);
            cart.getItems().add(item);
            cart = cartRepo.save(cart);
            return mapToResponseDto(cart);
        } else {
            throw new RuntimeException("Cart not found");
        }
    }

    @Override
    public CartResponseDto updateItemInCart(Long cartId, Long itemId, CartItemRequestDto itemRequest) {
        Optional<CartItem> itemOpt = cartItemRepo.findById(itemId);
        if (itemOpt.isPresent()) {
            CartItem item = itemOpt.get();
            item.setProductId(itemRequest.getProductId());
            item.setQuantity(itemRequest.getQuantity());
            cartItemRepo.save(item);
            Cart cart = item.getCart();
            return mapToResponseDto(cart);
        } else {
            throw new RuntimeException("Cart item not found");
        }
    }

    @Override
    public CartResponseDto removeItemFromCart(Long cartId, Long itemId) {
        Optional<CartItem> itemOpt = cartItemRepo.findById(itemId);
        if (itemOpt.isPresent()) {
            CartItem item = itemOpt.get();
            Cart cart = item.getCart();
            cart.getItems().remove(item);
            cartItemRepo.delete(item);
            cartRepo.save(cart);
            return mapToResponseDto(cart);
        } else {
            throw new RuntimeException("Cart item not found");
        }
    }

    private CartResponseDto mapToResponseDto(Cart cart) {
        CartResponseDto dto = new CartResponseDto();
        dto.setId(cart.getId());
        dto.setUserId(cart.getUserId());
        dto.setItems(cart.getItems().stream()
                .map(this::mapToCartItemResponseDto)
                .collect(Collectors.toList()));
        return dto;
    }

    private CartItemResponseDto mapToCartItemResponseDto(CartItem item) {
        CartItemResponseDto dto = new CartItemResponseDto();
        dto.setId(item.getId());
        dto.setProductId(item.getProductId());
        dto.setQuantity(item.getQuantity());
        return dto;
    }

    private CartItem mapToCartItem(CartItemRequestDto dto) {
        CartItem item = new CartItem();
        item.setProductId(dto.getProductId());
        item.setQuantity(dto.getQuantity());
        return item;
    }
}