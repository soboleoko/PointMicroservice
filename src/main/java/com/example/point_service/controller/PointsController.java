package com.example.point_service.controller;

import com.example.point_service.model.dto.*;
import com.example.point_service.service.PointsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/points")
@RequiredArgsConstructor
public class PointsController {

    private final PointsService service;

    @GetMapping("/{userId}/balance")
    public PointsBalanceDTO getBalance(@PathVariable Long userId) {
        return service.getBalance(userId);
    }

    @GetMapping("/{userId}/transactions")
    public List<PointsTransactionDTO> getTransactions(@PathVariable Long userId) {
        return service.getTransactions(userId);
    }

    @PostMapping("/{userId}/earn")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void earn(@PathVariable Long userId,
                     @RequestBody EarnPointsDTO dto) {
        dto.setUserId(userId);
        service.earnPoints(dto);
    }

    @PostMapping("/{userId}/redeem")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void redeem(@PathVariable Long userId,
                       @RequestBody RedeemPointsDTO dto) {
        service.redeemPoints(userId, dto);
    }
}
