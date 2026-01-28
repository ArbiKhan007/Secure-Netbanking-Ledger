package com.example.ledger.utility;

import com.example.ledger.dto.TransactionRequest;
import com.example.ledger.dto.TransactionResponseDto;
import com.example.ledger.enums.TransactionStatus;
import com.example.ledger.models.Transaction;

import java.time.LocalDateTime;

public class MappingUtils {
    public static Transaction fromDtoWithoutStatus(TransactionRequest transactionRequest, String txtId){
        return Transaction.builder()
                .txnId(txtId)
                .customerId(transactionRequest.getCustomerId())
                .senderAccountId(transactionRequest.getSenderAccountId())
                .receiverAccountId(transactionRequest.getReceiverAccountId())
                .amount(transactionRequest.getAmount())
                .txnType(transactionRequest.getTxnType())
                .createdAt(LocalDateTime.now())
                .build();
    }

    public static TransactionResponseDto toDto(Transaction transaction){
        return TransactionResponseDto.builder()
                .transactionId(transaction.getTxnId())
                .status(transaction.getStatus())
                .amount(transaction.getAmount())
                .createdAt(transaction.getCreatedAt())
                .build();
    }
}
