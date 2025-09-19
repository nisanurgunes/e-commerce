/* (C)2025 */
package com.fullstack.e_commerce.repository;

import com.fullstack.e_commerce.entity.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Products, Long> {}
