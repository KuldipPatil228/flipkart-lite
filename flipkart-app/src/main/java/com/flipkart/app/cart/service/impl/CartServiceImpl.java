package com.flipkart.app.cart.service.impl;

import com.flipkart.app.cart.dto.AddToCartRequest;
import com.flipkart.app.cart.dto.CartItemDto;
import com.flipkart.app.cart.dto.UpdateCartRequest;
import com.flipkart.app.cart.entity.CartItem;
import com.flipkart.app.cart.repository.CartRepository;
import com.flipkart.app.cart.service.CartService;
import com.flipkart.app.inventory.entity.Inventory;
import com.flipkart.app.inventory.repository.InventoryRepository;
import com.flipkart.app.product.repository.ProductRepository;
import com.flipkart.app.user.entity.User;
import com.flipkart.app.user.repository.UserRepository;
import com.flipkart.common.exception.AppException;
import com.flipkart.common.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Default implementation of CartService.
 */
@Service
@RequiredArgsConstructor
public class CartServiceImpl implements CartService {

    private final CartRepository cartRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;
    private final InventoryRepository inventoryRepository;

    @Override
    @Transactional
    public CartItemDto addToCart(String email, AddToCartRequest request) {
        User user = getUserByEmail(email);
        CartItem existing = cartRepository.findByUserIdAndProductId(user.getId(), request.getProductId())
                .orElse(null);

        int newQty = request.getQty() + (existing != null ? existing.getQty() : 0);
        validateStock(request.getProductId(), newQty);

        CartItem item = existing != null
                ? existing
                : CartItem.builder()
                        .userId(user.getId())
                        .productId(request.getProductId())
                        .build();
        item.setQty(newQty);

        return toDto(cartRepository.save(item));
    }

    @Override
    public List<CartItemDto> getMyCart(String email) {
        User user = getUserByEmail(email);
        return cartRepository.findByUserId(user.getId())
                .stream()
                .map(this::toDto)
                .toList();
    }

    @Override
    @Transactional
    public CartItemDto updateQuantity(String email, Long itemId, UpdateCartRequest request) {
        User user = getUserByEmail(email);
        CartItem item = getOwnedCartItem(user.getId(), itemId);
        validateStock(item.getProductId(), request.getQty());

        item.setQty(request.getQty());
        return toDto(cartRepository.save(item));
    }

    @Override
    @Transactional
    public void removeItem(String email, Long itemId) {
        User user = getUserByEmail(email);
        CartItem item = getOwnedCartItem(user.getId(), itemId);
        cartRepository.delete(item);
    }

    @Override
    @Transactional
    public void clearCart(String email) {
        User user = getUserByEmail(email);
        cartRepository.deleteByUserId(user.getId());
    }

    private User getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));
    }

    private CartItem getOwnedCartItem(Long userId, Long itemId) {
        CartItem item = cartRepository.findById(itemId)
                .orElseThrow(() -> new ResourceNotFoundException("Cart item not found with id: " + itemId));

        if (!item.getUserId().equals(userId)) {
            throw new AppException("You are not allowed to modify this cart item", HttpStatus.FORBIDDEN);
        }
        return item;
    }

    private void validateStock(Long productId, int requestedQty) {
        if (!productRepository.existsById(productId)) {
            throw new ResourceNotFoundException("Product not found with id: " + productId);
        }

        Inventory inventory = inventoryRepository.findByProductId(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Inventory not found for productId: " + productId));

        int stock = inventory.getStockQty() != null ? inventory.getStockQty() : 0;
        int reserved = inventory.getReservedQty() != null ? inventory.getReservedQty() : 0;
        int available = stock - reserved;

        if (requestedQty > available) {
            throw new AppException("Insufficient stock available: " + available, HttpStatus.BAD_REQUEST);
        }
    }

    private CartItemDto toDto(CartItem item) {
        return CartItemDto.builder()
                .id(item.getId())
                .userId(item.getUserId())
                .productId(item.getProductId())
                .qty(item.getQty())
                .build();
    }
}
