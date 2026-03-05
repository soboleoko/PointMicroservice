package com.example.point_service.repository;

import com.example.point_service.model.entity.PointsTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDateTime;
import java.util.List;

public interface PointsTransactionRepository
        extends JpaRepository<PointsTransaction, Long> {

    List<PointsTransaction> findByAccountUserId(Long userId);

    boolean existsByTransactionId(String transactionId);

    @Query("""
            SELECT t FROM PointsTransaction t
            WHERE t.type = 'EARN'
            AND t.createdAt < :expirationDate
            """)
    List<PointsTransaction> findExpiredEarnTransactions(LocalDateTime expirationDate);
}
