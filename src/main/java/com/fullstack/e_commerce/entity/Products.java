/* (C)2025 */
package com.fullstack.e_commerce.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.Instant;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "products")
public class Products {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "product_id")
  private Long productId;

  @Column(name = "name", nullable = false)
  private String name;

  @Column(name = "description", nullable = false)
  private String description;

  @Column(name = "price", nullable = false)
  private BigDecimal price;

  @Column(name = "popularity", nullable = false)
  private Integer popularity;

  @Column(name = "imageUrl", nullable = false)
  private String imageUrl;

  @Column(name = "created_at", nullable = false)
  private Instant created_at;

  @Column(name = "created_by", nullable = false)
  private String created_by;

  @Column(name = "updated_at", nullable = false)
  private Instant updated_at;

  @Column(name = "updated_by", nullable = false)
  private String updated_by;
}
