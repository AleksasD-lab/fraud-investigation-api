package com.example.fraud.risk;

import java.util.Objects;

public record FraudRuleResult (
            String ruleName,
            boolean triggered,
            int score,
            String reason) {

    public FraudRuleResult {
        if (score < 0) {
            throw new IllegalArgumentException("Risk score cannot be negative");
        }

        Objects.requireNonNull(ruleName, "Rule name cannot be null");
        Objects.requireNonNull(reason, "Reason cannot be null");
    }
}