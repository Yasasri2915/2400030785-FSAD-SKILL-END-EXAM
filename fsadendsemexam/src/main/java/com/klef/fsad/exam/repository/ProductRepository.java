package com.klef.fsad.exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klef.fsad.exam.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}