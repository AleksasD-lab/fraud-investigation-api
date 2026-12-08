
package com.example.fraud.risk;

import com.example.fraud.transaction.model.Transaction;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class RiskAssessmentServiceTest {

    @ParameterizedTest
    @CsvSource({
            "0, LOW",
            "24, LOW",
            "25, MEDIUM",
            "49, MEDIUM",
            "50, HIGH",
            "74, HIGH",
            "75, CRITICAL"
    })
    void shouldDetermineCorrectRiskLevel(int score, RiskLevel expectedLevel) {
        FraudRule rule = transaction ->
                new FraudRuleResult("TEST_RULE", true, score, "Test reason");

        RiskAssessmentService service =
                new RiskAssessmentService(List.of(rule));

        RiskAssessmentResult result = service.assess(createTransaction());

        assertEquals(score, result.totalScore());
        assertEquals(expectedLevel, result.riskLevel());
    }

    @Test
    void shouldAggregateScoresFromAllRules() {
        FraudRule highAmountRule = transaction ->
                new FraudRuleResult("HIGH_AMOUNT", true, 40, "High amount");

        FraudRule highRiskCountryRule = transaction ->
                new FraudRuleResult("HIGH_RISK_COUNTRY", true, 35, "High-risk country");

        RiskAssessmentService service =
                new RiskAssessmentService(List.of(
                        highAmountRule,
                        highRiskCountryRule
                ));

        RiskAssessmentResult result = service.assess(createTransaction());

        assertEquals(75, result.totalScore());
        assertEquals(RiskLevel.CRITICAL, result.riskLevel());
        assertEquals(2, result.ruleResults().size());
    }

    @Test
    void shouldReturnLowRiskWhenNoRulesAreRegistered() {
        RiskAssessmentService service =
                new RiskAssessmentService(List.of());

        RiskAssessmentResult result = service.assess(createTransaction());

        assertEquals(0, result.totalScore());
        assertEquals(RiskLevel.LOW, result.riskLevel());
        assertTrue(result.ruleResults().isEmpty());
    }

    private Transaction createTransaction() {
        return new Transaction(
                UUID.randomUUID(),
                BigDecimal.valueOf(100),
                "EUR",
                "LT"
        );
    }
}