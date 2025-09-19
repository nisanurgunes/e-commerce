/* (C)2025 */
package com.fullstack.e_commerce.service;

import com.fullstack.e_commerce.dto.ProductDto;
import com.fullstack.e_commerce.entity.Products;
import com.fullstack.e_commerce.repository.ProductRepository;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class ProductService {
  private final ProductRepository productRepository;

  public List<ProductDto> getProducts() {

    return productRepository.findAll().stream().map(this::transform).collect(Collectors.toList());
  }

  private ProductDto transform(Products product) {
    return new ProductDto(
        product.getProductId(),
        product.getName(),
        product.getDescription(),
        product.getPrice(),
        product.getPopularity(),
        product.getImageUrl(),
        product.getCreated_at(),
        product.getCreated_by(),
        product.getUpdated_at(),
        product.getUpdated_by());
  }
}
// entity için mutable// record dto'larda kullan
