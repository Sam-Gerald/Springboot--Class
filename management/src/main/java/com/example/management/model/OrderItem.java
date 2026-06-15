package com.example.management.model;

import org.hibernate.query.sql.internal.ParameterRecognizerImpl;

import java.math.BigDecimal;

public class OrderItem {
    private Long id;
    private Product product;
    private Integer quantity;
    private BigDecimal price;
    private Order order;
}
