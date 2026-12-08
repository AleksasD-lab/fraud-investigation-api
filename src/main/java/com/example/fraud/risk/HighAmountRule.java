package com.example.fraud.risk;

import com.example.fraud.transaction.model.Transaction;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Objects;

@Component
public class HighAmountRule implements FraudRule {
    private final BigDecimal threshold;

    public HighAmountRule(
            @Value("${fraud.rules.high-amount.threshold:5000}")
            BigDecimal threshold) {
        this.threshold = Objects.requireNonNull(threshold);
        if (threshold.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Threshold must be greater than zero");
        }
    }

    @Override
    public FraudRuleResult evaluate(Transaction transaction) {
        if (transaction.getAmount().compareTo(threshold) > 0) {
            return new FraudRuleResult("HIGH_AMOUNT",  true,  40, "High amount transaction");
        } else {
            return new FraudRuleResult("HIGH_AMOUNT",  false,  0, "Average transaction");
        }
    }
}
