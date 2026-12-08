package com.example.fraud.transaction;

import com.example.fraud.risk.RiskAssessmentResult;
import com.example.fraud.risk.RiskAssessmentService;
import com.example.fraud.transaction.dto.TransactionRequest;
import com.example.fraud.transaction.dto.TransactionResponse;
import com.example.fraud.transaction.model.Transaction;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class TransactionService {

    private final TransactionMapper transactionMapper;
    private final TransactionRepository transactionRepository;
    private final RiskAssessmentService riskAssessmentService;

    public TransactionService(
            TransactionRepository transactionRepository,
            TransactionMapper transactionMapper,
            RiskAssessmentService riskAssessmentService) {
        this.transactionRepository = transactionRepository;
        this.transactionMapper = transactionMapper;
        this.riskAssessmentService = riskAssessmentService;
    }

    public TransactionResponse createTransaction(TransactionRequest request) {

        Transaction transaction = transactionMapper.toEntity(request);

        transaction.setCreatedAt(Instant.now());
        Transaction savedTransaction = transactionRepository.save(transaction);
        RiskAssessmentResult assessment = riskAssessmentService.assess(savedTransaction);

        return transactionMapper.toResponse(savedTransaction, assessment);
    }
}