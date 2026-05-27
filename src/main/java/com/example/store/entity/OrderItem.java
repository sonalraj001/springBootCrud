package com.example.store.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name="order_item")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Id;

    @Column(nullable = false)
    private Integer quantity;

    @Column(name="price_at_purchase", nullable = false)
    private BigDecimal priceAtPuchase;

    @ManyToOne
    @JoinColumn(name="order_id",nullable = false)
    private order order;

    @ManyToOne
    @JoinColumn(name="product_id",nullable = false)
    private product product;



}
