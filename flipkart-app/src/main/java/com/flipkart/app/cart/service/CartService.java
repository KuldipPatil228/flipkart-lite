package com.flipkart.app.cart.service;

import com.flipkart.app.cart.dto.AddToCartRequest;
import com.flipkart.app.cart.dto.CartItemDto;
import com.flipkart.app.cart.dto.UpdateCartRequest;

import java.util.List;

/**
 * Service contract for cart operations.
 */
public interface CartService {

    CartItemDto addToCart(String email, AddToCartRequest request);

    List<CartItemDto> getMyCart(String email);

    CartItemDto updateQuantity(String email, Long itemId, UpdateCartRequest request);

    void removeItem(String email, Long itemId);

    void clearCart(String email);
}
