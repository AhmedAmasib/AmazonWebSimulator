package com.souq.Souqmysql.repository;

import com.souq.Souqmysql.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}