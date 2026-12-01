package com.flipkart.app.order.entity;

/**
 * Lifecycle statuses for an order.
 */
public enum OrderStatus {
    PENDING,
    PAYMENT_FAILED,
    CONFIRMED,
    CANCELLED
}
