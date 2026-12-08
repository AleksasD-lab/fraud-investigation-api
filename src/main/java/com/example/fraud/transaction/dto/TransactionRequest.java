package com.example.fraud.transaction.dto;

import java.math.BigDecimal;
import java.util.UUID;

public record TransactionRequest(UUID customerId,
                                 BigDecimal amount,
                                 String currency,
                                 String country) {
}