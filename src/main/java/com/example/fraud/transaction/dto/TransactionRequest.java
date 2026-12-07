package com.example.fraud.transaction.dto;

import java.math.BigDecimal;
import java.util.UUID;

public class TransactionRequest {
    private UUID customerID;
    private BigDecimal amount;
    private String currency;
    private String country;

    public TransactionRequest(UUID customerID, BigDecimal amount, String currency, String country) {
        this.customerID = customerID;
        this.amount = amount;
        this.currency = currency;
        this.country = country;
    }

    public UUID getCustomerID() {
        return customerID;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getCurrency() {
        return currency;
    }

    public String getCountry() {
        return country;
    }
}
