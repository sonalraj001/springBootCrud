package com.example.store.repository;

import com.example.store.entity.order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface orderRepository extends JpaRepository<order,Long> {
}
