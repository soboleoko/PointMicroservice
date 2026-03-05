package com.example.point_service.model.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class EarnPointsDTO {
    private Long userId;
    @NotNull
    @Positive
    private BigDecimal points;
    private String source;
    private String sourceId;
    private String transactionId;
}
