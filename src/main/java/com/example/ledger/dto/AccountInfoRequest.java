package com.example.ledger.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AccountInfoRequest {
    @NotBlank(message = "Customer Id cannot be blank")
    private String customerId;
}
