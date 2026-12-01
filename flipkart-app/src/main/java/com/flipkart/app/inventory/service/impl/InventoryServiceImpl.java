package com.flipkart.app.inventory.service.impl;

import com.flipkart.app.inventory.dto.InventoryDto;
import com.flipkart.app.inventory.entity.Inventory;
import com.flipkart.app.inventory.repository.InventoryRepository;
import com.flipkart.app.inventory.service.InventoryService;
import com.flipkart.common.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * Default implementation of InventoryService.
 */
@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;

    @Override
    public InventoryDto getInventoryByProductId(Long productId) {
        Inventory inventory = inventoryRepository.findByProductId(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Inventory not found for productId: " + productId));
        return toDto(inventory);
    }

    private InventoryDto toDto(Inventory inventory) {
        int stock = inventory.getStockQty() != null ? inventory.getStockQty() : 0;
        int reserved = inventory.getReservedQty() != null ? inventory.getReservedQty() : 0;

        return InventoryDto.builder()
                .id(inventory.getId())
                .productId(inventory.getProductId())
                .stockQty(stock)
                .reservedQty(reserved)
                .availableQty(stock - reserved)
                .build();
    }
}
