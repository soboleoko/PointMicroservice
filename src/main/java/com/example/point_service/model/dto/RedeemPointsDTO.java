package com.example.point_service.model.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RedeemPointsDTO {
    @NotNull
    @Positive
    private BigDecimal points;
    private String reason;
    private String transactionId;
}
