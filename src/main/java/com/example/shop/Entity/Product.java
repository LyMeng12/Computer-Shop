package com.example.shop.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    private String productName;

    private Double productPrice;

    private Long productQuantity;

    private Double productAmount;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
}
