package com.example.ledger.service;

import com.example.ledger.dto.AccountInfoRequest;
import com.example.ledger.dto.CreateBankAccRequest;
import com.example.ledger.enums.AccountStatus;
import com.example.ledger.exceptions.AccountNotFoundException;
import com.example.ledger.exceptions.TransactionLogicException;
import com.example.ledger.models.Account;
import com.example.ledger.repository.AccountRepository;
import jakarta.validation.constraints.NotBlank;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AccountService {
    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public Account createAccount(CreateBankAccRequest bankAccRequest){
        Account account=Account.builder()
                .accountStatus(AccountStatus.ACTIVE)
                .accountType(bankAccRequest.getType())
                .accountId(bankAccRequest.getAccountId())
                .customerId(bankAccRequest.getCustomerId())
                .balance(BigDecimal.valueOf(0))
                .createdAt(LocalDateTime.now())
                .updatedAt(null)
                .build();
        return accountRepository.save(account);
    }

    public Optional<Account> findByCustomerId(@NotBlank(message = "Customer Id is required") String customerId) {
        return accountRepository.findByCustomerId(customerId);
    }

    public boolean findByAccount(@NotBlank(message = "A/C Id is required") String accountId) {
        return accountRepository.existsById(accountId);
    }

    public void credit(BigDecimal depositedAmt, Account account) {
        account.setBalance(account.getBalance().add(depositedAmt));
    }

    public void debit(BigDecimal deductedAmount, Account account) {
        account.setBalance(account.getBalance().subtract(deductedAmount));
    }

    @Transactional
    public Account getAccountForUpdate(String accountId) {
        return accountRepository.findByIdForUpdate(accountId).orElseThrow(
                ()->new TransactionLogicException("Account not found")
        );
    }

    public List<Account> findAllAccount(AccountInfoRequest accountInfoRequest) {
        return accountRepository.findAllByCustomerId(accountInfoRequest.getCustomerId()).orElseThrow(
                ()->new AccountNotFoundException("Account not found")
        );
    }

//    public BigDecimal getCurrentBalance(AccountInfoRequest accountInfoRequest) {
////        return accountRepository.findById(accountInfoRequest.getAccId()).orElseThrow(
////                ()->new AccountNotFoundException("Account not found")
////        ).getBalance();
//    }
}
