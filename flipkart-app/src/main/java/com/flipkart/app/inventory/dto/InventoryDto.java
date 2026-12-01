package com.flipkart.app.inventory.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Data transfer object for product stock details.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InventoryDto {

    private Long id;
    private Long productId;
    private Integer stockQty;
    private Integer reservedQty;
    private Integer availableQty;
}
