package com.example.store.repository;

import com.example.store.entity.product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository <product,Long> {
}
