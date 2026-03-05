package com.example.point_service.model.entity;

import com.example.point_service.model.enums.TransactionType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "points_transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PointsTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id", nullable = false)
    private PointsAccount account;
    @Column(nullable = false)
    private BigDecimal points;
    @Column
    @Enumerated(EnumType.STRING)
    private TransactionType type;
    @Column
    private String sourceId;
    @Column(nullable = false, unique = true)
    private String transactionId;
    @Column
    private LocalDateTime createdAt;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PointsTransaction pointsTransaction)) return false;
        return id != null && id.equals(pointsTransaction.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
