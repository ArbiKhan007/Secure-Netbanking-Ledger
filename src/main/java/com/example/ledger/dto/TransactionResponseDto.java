package com.example.ledger.dto;

import com.example.ledger.enums.TransactionStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TransactionResponseDto {
    private String transactionId;
    private BigDecimal amount;
    private TransactionStatus status;
    private LocalDateTime createdAt;
}