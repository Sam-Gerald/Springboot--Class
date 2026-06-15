package com.example.management.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CartitemRequest {
    private Long productid;
    private  Integer quantity;
}
