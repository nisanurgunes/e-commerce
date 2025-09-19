/* (C)2025 */
package com.fullstack.e_commerce.controller;

import com.fullstack.e_commerce.dto.ProductDto;
import com.fullstack.e_commerce.service.ProductService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("products")
public class ProductController {
  private final ProductService productService;

  @GetMapping
  public List<ProductDto> getProducts() {
    return productService.getProducts();
  }
}
