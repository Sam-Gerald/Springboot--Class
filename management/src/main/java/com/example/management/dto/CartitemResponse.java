package com.example.management.dto;


import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

import java.math.BigDecimal;

@Data
@JsonPropertyOrder({"id","employee","product","quantity","price"})
public class CartitemResponse {
    private Long id;

    private  Integer quantity;
    private BigDecimal price;
}
