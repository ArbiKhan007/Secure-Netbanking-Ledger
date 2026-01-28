package com.example.ledger.dto;

import com.example.ledger.enums.AccountStatus;
import com.example.ledger.enums.AccountType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateBankAccRequest {
    @Id
    private String accountId;
    private String customerId;
    private AccountType type;
    private AccountStatus status;
    private Double accountLimit;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
