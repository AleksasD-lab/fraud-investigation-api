package com.example.fraud.transaction;

import org.springframework.stereotype.Component;

@Component
public class TransactionMapper {
    public Transaction toEntity(TransactionRequest request) {
    }

    public TransactionResponse toResponse(Transaction savedTransaction) {
    }
}
