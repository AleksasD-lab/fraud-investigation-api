package com.example.fraud.transaction;

import java.math.BigDecimal;
import java.util.UUID;

class TransactionRequest {
    private UUID customerID;
    private BigDecimal amount;
    private String currency;
    private String country;
}
