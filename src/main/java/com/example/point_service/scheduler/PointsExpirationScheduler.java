package com.example.point_service.scheduler;

import com.example.point_service.model.entity.PointsAccount;
import com.example.point_service.model.entity.PointsTransaction;
import com.example.point_service.model.enums.TransactionType;
import com.example.point_service.repository.PointsTransactionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class PointsExpirationScheduler {

    private final PointsTransactionRepository transactionRepository;

    @Scheduled(cron = "0 0 3 * * *")
    @Transactional
    public void expirePoints() {

        LocalDateTime expirationDate = LocalDateTime.now().minusYears(2);

        List<PointsTransaction> expired =
                transactionRepository.findExpiredEarnTransactions(expirationDate);

        log.info("Ilość wygasających transakcji: {}", expired.size());

        for (PointsTransaction earn : expired) {

            PointsAccount account = earn.getAccount();

            BigDecimal points = earn.getPoints();

            account.setBalance(account.getBalance().subtract(points));

            transactionRepository.save(
                    new PointsTransaction(
                            null,
                            account,
                            points,
                            TransactionType.EXPIRE,
                            "EXPIRE-" + earn.getId(),
                            "EXPIRE-" + earn.getId(),
                            LocalDateTime.now()
                    )
            );
        }
    }
}