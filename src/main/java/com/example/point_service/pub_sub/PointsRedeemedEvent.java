package com.example.point_service.pub_sub;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class PointsRedeemedEvent {
    private Long userId;
    private BigDecimal points;
    private BigDecimal newBalance;
    private String transactionId;
}
