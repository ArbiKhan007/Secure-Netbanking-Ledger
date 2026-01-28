package com.example.ledger.controllers;

import com.example.ledger.dto.AccountInfoRequest;
import com.example.ledger.dto.CreateBankAccRequest;
import com.example.ledger.dto.TransactionRequest;
import com.example.ledger.models.Account;
import com.example.ledger.service.AccountService;
import com.example.ledger.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/ledger")
public class LedgerController {
    private final AccountService accountService;
    private final TransactionService transactionService;

    LedgerController(AccountService accountService, TransactionService transactionService){
        this.accountService=accountService;
        this.transactionService=transactionService;
    }

    @PostMapping("/create-account")
    public ResponseEntity<?> createLedgerAccount(@Valid @RequestBody CreateBankAccRequest bankAccRequest){
        return ResponseEntity.ok(accountService.createAccount(bankAccRequest));
    }

    @PostMapping("/get-accounts")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<List<Account>> getAccounts(@Valid @RequestBody AccountInfoRequest accountInfoRequest){
        return ResponseEntity.ok(accountService.findAllAccount(accountInfoRequest));
    }

//    @PostMapping("/check-balance")
//    public ResponseEntity<?> getCurrentBalance(@Valid @RequestBody AccountInfoRequest accountInfoRequest){
//        return ResponseEntity.ok(accountService.getCurrentBalance(accountInfoRequest));
//    }

    @PostMapping("/transfer")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> transferAmt(@RequestBody TransactionRequest transaction){
        return ResponseEntity.ok(transactionService.createTransaction(transaction));
    }
}
