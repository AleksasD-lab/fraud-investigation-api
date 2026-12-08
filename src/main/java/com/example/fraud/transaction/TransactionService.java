package com.example.fraud.transaction;

import com.example.fraud.transaction.dto.TransactionRequest;
import com.example.fraud.transaction.dto.TransactionResponse;
import com.example.fraud.transaction.model.Transaction;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class TransactionService {

    private final TransactionMapper transactionMapper;
    private final TransactionRepository transactionRepository;

    public TransactionService(
            TransactionRepository transactionRepository,
            TransactionMapper transactionMapper) {
        this.transactionRepository = transactionRepository;
        this.transactionMapper = transactionMapper;
    }

    public TransactionResponse createTransaction(TransactionRequest request) {

        Transaction transaction = transactionMapper.toEntity(request);

        transaction.setCreatedAt(Instant.now());
        Transaction savedTransaction = transactionRepository.save(transaction);

        return transactionMapper.toResponse(savedTransaction);
    }
}