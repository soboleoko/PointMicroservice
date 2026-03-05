package com.example.point_service.model.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PointsTransactionDTO {
    private BigDecimal points;
    private String type;
    private String sourceId;
    private String transactionId;
    private LocalDateTime createdAt;
}
