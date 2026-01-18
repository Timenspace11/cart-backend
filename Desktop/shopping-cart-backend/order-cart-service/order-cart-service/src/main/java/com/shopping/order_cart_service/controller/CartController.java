package com.shopping.order_cart_service.controller;

import com.shopping.order_cart_service.model.CartRequestDto;
import com.shopping.order_cart_service.model.CartResponseDto;
import com.shopping.order_cart_service.model.CartItemRequestDto;
import com.shopping.order_cart_service.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/carts")
public class CartController {

    @Autowired
    private CartService cartService;

    // Get cart for a user
    @GetMapping("/{userId}")
    public ResponseEntity<CartResponseDto> getCartByUserId(@PathVariable Long userId) {
        CartResponseDto cart = cartService.getCartByUserId(userId);
        return ResponseEntity.ok(cart);
    }

    // Create a new cart
    @PostMapping
    public ResponseEntity<CartResponseDto> createCart(@RequestBody CartRequestDto cartRequest) {
        CartResponseDto cart = cartService.createCart(cartRequest);
        return ResponseEntity.ok(cart);
    }

    // Update an existing cart
    @PutMapping("/{id}")
    public ResponseEntity<CartResponseDto> updateCart(@PathVariable Long id, @RequestBody CartRequestDto cartRequest) {
        CartResponseDto cart = cartService.updateCart(id, cartRequest);
        return ResponseEntity.ok(cart);
    }

    // Delete a cart
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCart(@PathVariable Long id) {
        cartService.deleteCart(id);
        return ResponseEntity.noContent().build();
    }

    // Add item to cart
    @PostMapping("/{cartId}/items")
    public ResponseEntity<CartResponseDto> addItemToCart(@PathVariable Long cartId, @RequestBody CartItemRequestDto itemRequest) {
        CartResponseDto cart = cartService.addItemToCart(cartId, itemRequest);
        return ResponseEntity.ok(cart);
    }

    // Update item in cart
    @PutMapping("/{cartId}/items/{itemId}")
    public ResponseEntity<CartResponseDto> updateItemInCart(@PathVariable Long cartId, @PathVariable Long itemId, @RequestBody CartItemRequestDto itemRequest) {
        CartResponseDto cart = cartService.updateItemInCart(cartId, itemId, itemRequest);
        return ResponseEntity.ok(cart);
    }

    // Remove item from cart
    @DeleteMapping("/{cartId}/items/{itemId}")
    public ResponseEntity<CartResponseDto> removeItemFromCart(@PathVariable Long cartId, @PathVariable Long itemId) {
        CartResponseDto cart = cartService.removeItemFromCart(cartId, itemId);
        return ResponseEntity.ok(cart);
    }
}