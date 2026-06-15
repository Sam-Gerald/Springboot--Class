package com.example.management.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

import java.math.BigDecimal;
@Data
@JsonPropertyOrder({"id","productName","discription","price","stockQuantity","imageUrl","Category","active"})
public class ProductResponse {
    private Long id;
    private String productName;
    private String discription;
    private BigDecimal price;
    private Integer stockQuantity;
    private String imageUrl;
    private String Category;
    private Boolean active=true;
}
