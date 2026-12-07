package com.example.fraud.transaction;

import com.example.fraud.transaction.dto.TransactionRequest;
import com.example.fraud.transaction.dto.TransactionResponse;
import com.example.fraud.transaction.model.Transaction;
import org.springframework.stereotype.Component;

@Component
public class TransactionMapper {
    public Transaction toEntity(TransactionRequest request) {
        return
        new Transaction(
        request.getCustomerID(),
        request.getAmount(),
        request.getCurrency(),
        request.getCountry()
        );
    }

    public TransactionResponse toResponse(Transaction savedTransaction) {
        return new TransactionResponse(
                savedTransaction.getId(),
                savedTransaction.getAmount(),
                savedTransaction.getCurrency(),
                savedTransaction.getCountry(),
                savedTransaction.getCreatedAt());
    }
}