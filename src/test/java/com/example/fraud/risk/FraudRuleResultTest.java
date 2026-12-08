package com.example.fraud.risk;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.*;

class FraudRuleResultTest {

    @ParameterizedTest
    @ValueSource(ints = {0, 40})
    void shouldCreateResultWithValidScore(int score) {
        String ruleName = "HIGH_AMOUNT";
        boolean triggered = true;
        String reason = "High amount rule evaluated";

        FraudRuleResult result = new FraudRuleResult(
                ruleName, triggered, score, reason
        );

        assertNotNull(result);
        assertEquals(ruleName, result.ruleName());
        assertEquals(triggered, result.triggered());
        assertEquals(score, result.score());
        assertEquals(reason, result.reason());
    }

    @Test
    void shouldRejectNegativeScore() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new FraudRuleResult(
                        "NEGATIVE_AMOUNT",
                        true,
                        -1,
                        "Transaction amount below minimum"
                )
        );
    }

    @Test
    void shouldRejectNullName() {
        assertThrows(
                NullPointerException.class,
                () -> new FraudRuleResult(
                        null,
                        true,
                        10,
                        "Name cannot be blank"
                )
        );
    }

    @Test
    void shouldRejectNullReason() {
        assertThrows(
                NullPointerException.class,
                () -> new FraudRuleResult(
                        "NULL_REASON",
                        true,
                        10,
                        null
                )
        );
    }

}