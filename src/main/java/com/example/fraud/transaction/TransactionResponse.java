package com.example.fraud.transaction;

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
}
