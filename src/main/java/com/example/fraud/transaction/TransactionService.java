package com.example.fraud.transaction;

import org.springframework.stereotype.Service;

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

        // 1. Convert DTO into entity
        Transaction transaction = transactionMapper.toEntity(request);

        // 2. Persist entity
        Transaction savedTransaction = transactionRepository.save(transaction);

        // 3. Convert saved entity into response DTO
        return transactionMapper.toResponse(savedTransaction);
    }
}