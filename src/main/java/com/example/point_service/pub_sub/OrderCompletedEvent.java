package com.example.point_service.pub_sub;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class OrderCompletedEvent {
    private Long userId;
    private String orderId;
    private BigDecimal orderAmount;
    private String currency;
}
