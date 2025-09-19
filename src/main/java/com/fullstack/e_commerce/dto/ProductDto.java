/* (C)2025 */
package com.fullstack.e_commerce.dto;

import java.math.BigDecimal;
import java.time.Instant;

public record ProductDto(
    Long productId,
    String name,
    String description,
    BigDecimal price,
    Integer popularity,
    String imageUrl,
    Instant createdAt,
    String createdBy,
    Instant updatedAt,
    String updatedBy) {}
