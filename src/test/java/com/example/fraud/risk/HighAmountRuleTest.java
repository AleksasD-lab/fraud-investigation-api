
package com.example.fraud.risk;

import com.example.fraud.transaction.model.Transaction;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class HighAmountRuleTest {

    @ParameterizedTest
    @CsvSource({
            "6000, true, 40",
            "5000, false, 0",
            "2000, false, 0"
    })
    void shouldEvaluateTransactionAmount(
            int amount,
            boolean expectedTriggered,
            int expectedScore) {

        HighAmountRule rule =
                new HighAmountRule(BigDecimal.valueOf(5000));

        Transaction transaction = new Transaction(
                UUID.randomUUID(),
                BigDecimal.valueOf(amount),
                "EUR",
                "LT"
        );

        FraudRuleResult result = rule.evaluate(transaction);

        assertEquals(expectedTriggered, result.triggered());
        assertEquals(expectedScore, result.score());
        assertEquals("HIGH_AMOUNT", result.ruleName());
    }

    @Test
    void shouldRejectZeroThreshold() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new HighAmountRule(BigDecimal.ZERO)
        );
    }

    @Test
    void shouldRejectNegativeThreshold() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new HighAmountRule(BigDecimal.valueOf(-100))
        );
    }

    @Test
    void shouldRejectNullThreshold() {
        assertThrows(
                NullPointerException.class,
                () -> new HighAmountRule(null)
        );
    }
}