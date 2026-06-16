package com.example.management.dto;

import com.example.management.model.OrderStatus;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;


@Data

public class OrderResponse {
    private Long id;
    private BigDecimal total_Amount;
    private OrderStatus status;
    private List<OrderitemDTO> items;
    @CreationTimestamp
    private LocalDateTime createdAt;
}
