
package com.example.fraud.risk;

import com.example.fraud.transaction.model.Transaction;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RiskAssessmentService {

    private final List<FraudRule> fraudRules;

    public RiskAssessmentService(List<FraudRule> fraudRules) {
        this.fraudRules = fraudRules;
    }

    public RiskAssessmentResult assess(Transaction transaction) {

        List<FraudRuleResult> results = fraudRules.stream()
                .map(rule -> rule.evaluate(transaction))
                .toList();

        int totalScore = results.stream()
                .mapToInt(FraudRuleResult::score)
                .sum();

        RiskLevel riskLevel = determineRiskLevel(totalScore);

        return new RiskAssessmentResult(
                totalScore,
                riskLevel,
                results
        );
    }

    private RiskLevel determineRiskLevel(int score) {
        if (score >= 75) {
            return RiskLevel.CRITICAL;
        }

        if (score >= 50) {
            return RiskLevel.HIGH;
        }

        if (score >= 25) {
            return RiskLevel.MEDIUM;
        }

        return RiskLevel.LOW;
    }
}