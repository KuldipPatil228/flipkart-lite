package com.flipkart.app.order.service;

import com.flipkart.app.order.dto.OrderDto;

import java.util.List;

/**
 * Service contract for order operations.
 */
public interface OrderService {

    List<OrderDto> getOrdersByUserId(Long userId);

    OrderDto getOrderById(Long id);
}
