
package com.example.fraud.risk;

import java.util.List;

public record RiskAssessmentResult(
        int totalScore,
        RiskLevel riskLevel,
        List<FraudRuleResult> ruleResults
    ) {
    public RiskAssessmentResult {
        ruleResults = List.copyOf(ruleResults);
    }
}