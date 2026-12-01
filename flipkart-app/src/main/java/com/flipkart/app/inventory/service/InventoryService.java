package com.flipkart.app.inventory.service;

import com.flipkart.app.inventory.dto.InventoryDto;

/**
 * Service contract for inventory operations.
 */
public interface InventoryService {

    InventoryDto getInventoryByProductId(Long productId);
}
