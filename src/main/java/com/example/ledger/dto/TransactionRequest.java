package com.example.ledger.dto;

import com.example.ledger.enums.TransactionStatus;
import com.example.ledger.enums.TransactionType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionRequest {
    @NotBlank(message = "Customer Id is required")
    private String customerId;

    @NotBlank(message = "Sender account id is required")
    private String senderAccountId;

    @NotBlank(message = "Receiver account id is required")
    private String receiverAccountId;

    @NotNull(message = "Amount must be provided")
    @DecimalMin(value = "0.01", message = "Amount must be greater than zero")
    private BigDecimal amount;

    @NotNull(message = "Transaction type is required")
    private TransactionType txnType;
}