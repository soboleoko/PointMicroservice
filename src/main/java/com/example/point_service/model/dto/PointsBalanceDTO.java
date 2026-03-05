package com.example.point_service.model.dto;

import lombok.*;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PointsBalanceDTO {
    private Long userId;
    private BigDecimal balance;
}
