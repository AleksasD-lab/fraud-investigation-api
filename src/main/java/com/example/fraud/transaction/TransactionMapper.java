package com.example.fraud.transaction;

import com.example.fraud.risk.RiskAssessmentResult;
import com.example.fraud.transaction.dto.TransactionRequest;
import com.example.fraud.transaction.dto.TransactionResponse;
import com.example.fraud.transaction.model.Transaction;
import org.springframework.stereotype.Component;

@Component
public class TransactionMapper {
    public Transaction toEntity(TransactionRequest request) {
        return
        new Transaction(
        request.customerId(),
        request.amount(),
        request.currency(),
        request.country()
        );
    }

    public TransactionResponse toResponse(Transaction savedTransaction, RiskAssessmentResult riskAssessment) {
        return new TransactionResponse(
                savedTransaction.getId(),
                savedTransaction.getCustomerId(),
                savedTransaction.getAmount(),
                savedTransaction.getCurrency(),
                savedTransaction.getCountry(),
                savedTransaction.getCreatedAt(),
                riskAssessment
        );
    }
}