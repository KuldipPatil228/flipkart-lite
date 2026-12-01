package com.flipkart.app.product.config;

import com.flipkart.app.inventory.entity.Inventory;
import com.flipkart.app.inventory.repository.InventoryRepository;
import com.flipkart.app.product.entity.Product;
import com.flipkart.app.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

/**
 * Seeds initial sample products and inventory rows in dev profile when empty.
 */
@Slf4j
@Component
@Profile("dev")
@RequiredArgsConstructor
public class ProductDataSeeder implements CommandLineRunner {

    private static final int DEFAULT_STOCK_QTY = 10;

    private final ProductRepository productRepository;
    private final InventoryRepository inventoryRepository;

    @Override
    public void run(String... args) {
        if (productRepository.count() > 0) {
            return;
        }

        List<Product> sampleProducts = List.of(
                buildProduct("Apple iPhone 15", "128GB, Black, A16 Bionic chip", "74999.00", "Electronics", "Apple", 4.7),
                buildProduct("Samsung Galaxy S24", "256GB, Onyx Black, AMOLED display", "69999.00", "Electronics", "Samsung", 4.6),
                buildProduct("Sony WH-1000XM5", "Wireless noise cancelling headphones", "26990.00", "Audio", "Sony", 4.8),
                buildProduct("Nike Air Max 270", "Lightweight running shoes", "12995.00", "Footwear", "Nike", 4.4),
                buildProduct("Atomic Habits", "Paperback by James Clear", "499.00", "Books", "Penguin", 4.9)
        );

        List<Product> savedProducts = productRepository.saveAll(sampleProducts);
        for (Product product : savedProducts) {
            if (inventoryRepository.findByProductId(product.getId()).isEmpty()) {
                inventoryRepository.save(Inventory.builder()
                        .productId(product.getId())
                        .stockQty(DEFAULT_STOCK_QTY)
                        .reservedQty(0)
                        .build());
            }
        }

        log.info("Seeded {} sample products with initial inventory", savedProducts.size());
    }

    private Product buildProduct(
            String name,
            String description,
            String price,
            String category,
            String brand,
            Double rating) {
        return Product.builder()
                .name(name)
                .description(description)
                .price(new BigDecimal(price))
                .category(category)
                .brand(brand)
                .rating(rating)
                .build();
    }
}
