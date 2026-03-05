package com.example.point_service.service;

import com.example.point_service.exception.NotEnoughPointsException;
import com.example.point_service.exception.ResourceNotFoundException;
import com.example.point_service.mapper.PointsMapper;
import com.example.point_service.model.dto.*;
import com.example.point_service.model.entity.PointsAccount;
import com.example.point_service.model.entity.PointsTransaction;
import com.example.point_service.model.enums.TransactionType;
import com.example.point_service.pub_sub.PointsAddedEvent;
import com.example.point_service.pub_sub.PointsEventProducer;
import com.example.point_service.pub_sub.PointsRedeemedEvent;
import com.example.point_service.repository.PointsAccountRepository;
import com.example.point_service.repository.PointsTransactionRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PointsService {

    private final PointsAccountRepository accountRepository;
    private final PointsTransactionRepository transactionRepository;
    private final PointsMapper mapper;
    private final PointsEventProducer eventProducer;

    public PointsBalanceDTO getBalance(Long userId) {

        PointsAccount account = getAccount(userId);

        return new PointsBalanceDTO(userId, account.getBalance());
    }

    public List<PointsTransactionDTO> getTransactions(Long userId) {

        return mapper.toDtoList(
                transactionRepository.findByAccountUserId(userId)
        );
    }

    @Transactional
    public void earnPoints(EarnPointsDTO dto) {
        if (transactionRepository.existsByTransactionId(dto.getTransactionId())) {
            return;
        }

        PointsAccount account = getOrCreateAccount(dto.getUserId());

        account.setBalance(account.getBalance().add(dto.getPoints()));
        account.setUpdatedAt(LocalDateTime.now());

        PointsTransaction transaction = new PointsTransaction(
                null,
                account,
                dto.getPoints(),
                TransactionType.EARN,
                dto.getSourceId(),
                dto.getTransactionId(),
                LocalDateTime.now()
        );

        transactionRepository.save(transaction);

        eventProducer.publishPointsAdded(
                new PointsAddedEvent(
                        dto.getUserId(),
                        dto.getPoints(),
                        account.getBalance(),
                        dto.getTransactionId()
                )
        );
    }

    @Transactional
    public void redeemPoints(Long userId, RedeemPointsDTO dto) {

        if (transactionRepository.existsByTransactionId(dto.getTransactionId())) {
            return;
        }

        PointsAccount account = getAccount(userId);

        if (account.getBalance().compareTo(dto.getPoints()) < 0) {
            throw new NotEnoughPointsException("Brak wystarczającej ilości punktów", HttpStatus.BAD_REQUEST);
        }

        account.setBalance(account.getBalance().subtract(dto.getPoints()));
        account.setUpdatedAt(LocalDateTime.now());

        transactionRepository.save(
                new PointsTransaction(
                        null,
                        account,
                        dto.getPoints(),
                        TransactionType.REDEEM,
                        dto.getReason(),
                        dto.getTransactionId(),
                        LocalDateTime.now()
                )
        );

        eventProducer.publishPointsRedeemed(
                new PointsRedeemedEvent(
                        userId,
                        dto.getPoints(),
                        account.getBalance(),
                        dto.getTransactionId()
                )
        );
    }

    private PointsAccount getAccount(Long userId) {

        return accountRepository.findByUserId(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Nie znaleziono konta użytkownika o ID: " + userId, HttpStatus.NOT_FOUND));
    }

    private PointsAccount getOrCreateAccount(Long userId) {

        return accountRepository.findByUserId(userId)
                .orElseGet(() -> accountRepository.save(
                        new PointsAccount(
                                null,
                                userId,
                                BigDecimal.ZERO,
                                new ArrayList<>(),
                                LocalDateTime.now(),
                                null
                        )
                ));
    }
}