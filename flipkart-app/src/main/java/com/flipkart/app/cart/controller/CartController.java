package com.flipkart.app.cart.controller;

import com.flipkart.app.cart.dto.AddToCartRequest;
import com.flipkart.app.cart.dto.CartItemDto;
import com.flipkart.app.cart.dto.UpdateCartRequest;
import com.flipkart.app.cart.service.CartService;
import com.flipkart.common.dto.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST controller for cart endpoints.
 */
@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping("/add")
    public ResponseEntity<ApiResponse<CartItemDto>> addToCart(
            Authentication authentication,
            @Valid @RequestBody AddToCartRequest request) {
        CartItemDto item = cartService.addToCart(authentication.getName(), request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.ok("Item added to cart", item));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CartItemDto>>> getMyCart(Authentication authentication) {
        List<CartItemDto> items = cartService.getMyCart(authentication.getName());
        return ResponseEntity.ok(ApiResponse.ok("Cart fetched successfully", items));
    }

    @PutMapping("/{itemId}")
    public ResponseEntity<ApiResponse<CartItemDto>> updateQuantity(
            Authentication authentication,
            @PathVariable Long itemId,
            @Valid @RequestBody UpdateCartRequest request) {
        CartItemDto updated = cartService.updateQuantity(authentication.getName(), itemId, request);
        return ResponseEntity.ok(ApiResponse.ok("Cart item updated", updated));
    }

    @DeleteMapping("/{itemId}")
    public ResponseEntity<ApiResponse<Void>> removeItem(
            Authentication authentication,
            @PathVariable Long itemId) {
        cartService.removeItem(authentication.getName(), itemId);
        return ResponseEntity.ok(ApiResponse.ok("Cart item removed", null));
    }

    @DeleteMapping("/clear")
    public ResponseEntity<ApiResponse<Void>> clearCart(Authentication authentication) {
        cartService.clearCart(authentication.getName());
        return ResponseEntity.ok(ApiResponse.ok("Cart cleared successfully", null));
    }
}
