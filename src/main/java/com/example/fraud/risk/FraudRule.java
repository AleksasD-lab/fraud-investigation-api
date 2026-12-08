package com.example.fraud.risk;

import com.example.fraud.transaction.model.Transaction;
import jakarta.validation.constraints.NotNull;

public interface FraudRule {
    FraudRuleResult evaluate(@NotNull Transaction transaction);
}