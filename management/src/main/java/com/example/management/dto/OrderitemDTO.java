package com.example.management.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class OrderitemDTO {
    private  Long id;
    private Long productid;
    private Integer Quantity;
    private BigDecimal price;
    private  BigDecimal subTotal;
}
