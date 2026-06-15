package com.example.management.dto;

import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.Data;

import java.math.BigDecimal;
@Data
public class ProductRequest {

    private String productName;
    private String discription;
    private BigDecimal price;
    private Integer stockQuantity;
    private String imageUrl;
    private String Category;
    private Boolean active=true;
}
