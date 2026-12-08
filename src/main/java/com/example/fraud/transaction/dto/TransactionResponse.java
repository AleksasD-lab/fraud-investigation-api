package com.example.fraud.transaction.dto;

import com.example.fraud.risk.RiskAssessmentResult;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record TransactionResponse (UUID id,
                               UUID customerId,
                               BigDecimal amount,
                               String currency,
                               String country,
                               Instant createdAt,
                               RiskAssessmentResult riskAssessment) {
    }