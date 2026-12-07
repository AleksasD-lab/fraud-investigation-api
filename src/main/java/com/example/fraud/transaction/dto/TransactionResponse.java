package com.example.fraud.transaction.dto;

import com.example.fraud.transaction.RiskRule;

import java.math.BigDecimal;
import java.util.Date;
import java.util.UUID;

public class TransactionResponse {
    private String ID;
    private UUID customerID;
    private BigDecimal amount;
    private String currency;
    private String country;
    private String status;
    private RiskRule riskAssessment;
    private Date createdAt;

    public TransactionResponse(UUID customerID, BigDecimal amount, String currency, String country, Date createdAt) {
        this.customerID = customerID;
        this.amount = amount;
        this.currency = currency;
        this.country = country;
        this.createdAt = createdAt;
    }
}
