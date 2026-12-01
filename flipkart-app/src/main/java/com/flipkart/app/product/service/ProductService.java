package com.flipkart.app.product.service;

import com.flipkart.app.product.dto.CreateProductRequest;
import com.flipkart.app.product.dto.ProductDto;

import java.util.List;

/**
 * Service contract for product operations.
 */
public interface ProductService {

    ProductDto createProduct(CreateProductRequest request);

    List<ProductDto> getAllProducts();

    ProductDto getProductById(Long id);

    List<ProductDto> getProductsByCategory(String category);
}
