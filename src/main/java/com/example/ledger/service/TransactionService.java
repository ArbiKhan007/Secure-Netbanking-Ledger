package com.example.ledger.service;

import com.example.ledger.dto.TransactionRequest;
import com.example.ledger.dto.TransactionResponseDto;
import com.example.ledger.enums.AccountStatus;
import com.example.ledger.enums.TransactionStatus;
import com.example.ledger.exceptions.TransactionLogicException;
import com.example.ledger.models.Account;
import com.example.ledger.models.Transaction;
import com.example.ledger.repository.TransactionRepository;
import com.example.ledger.utility.MappingUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.Optional;
import java.util.UUID;

@Service
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final AccountService accountService;

    public TransactionService(TransactionRepository transactionRepository, AccountService accountService) {
        this.transactionRepository = transactionRepository;
        this.accountService=accountService;
    }

    @Transactional
    public TransactionResponseDto createTransaction(TransactionRequest request){
        String senderAccountId=request.getSenderAccountId();
        String receiverAccountId= request.getReceiverAccountId();

        if(senderAccountId.equals(receiverAccountId)){
            throw new TransactionLogicException("Sender and Receiver account cannot be same");
        }

        Account sender=accountService.getAccountForUpdate(senderAccountId);
        Account receiver=accountService.getAccountForUpdate(receiverAccountId);

        //Ownership check
        if(!sender.getCustomerId().equals(request.getCustomerId())){
            throw new TransactionLogicException("Sender account does not belong to customer");
        }

        //Account status check
        if(sender.getAccountStatus()!=AccountStatus.ACTIVE||receiver.getAccountStatus()!=AccountStatus.ACTIVE){
            throw new TransactionLogicException("Account inactive");
        }

        //Balance check
        if (!hasSufficientBalance(sender.getBalance(), request.getAmount())) {
            throw new TransactionLogicException("Insufficient balance");
        }

        //Create Txn Pending
        Transaction transaction= MappingUtils.fromDtoWithoutStatus(request, generateTxnId());
        transaction.setStatus(TransactionStatus.PENDING);
        transactionRepository.save(transaction);
        try{
            //Debit+Credit
            accountService.debit(transaction.getAmount(), sender);
            accountService.credit(transaction.getAmount(), receiver);
            transaction.setStatus(TransactionStatus.SUCCESS);
        } catch (RuntimeException e) {
            transaction.setStatus(TransactionStatus.FAILED);
            throw new RuntimeException(e);
        }finally {
            transactionRepository.save(transaction);
        }

        return MappingUtils.toDto(transaction);
    }

    private String generateTxnId() {
        return "TXN-" + UUID.randomUUID().toString().substring(0, 8);
    }

    public boolean hasSufficientBalance(BigDecimal accountBal, BigDecimal transactionAmt){
        return accountBal.compareTo(transactionAmt) >= 0;
    }
}
