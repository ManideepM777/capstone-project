package com.bank.transaction_service.service;

import com.bank.transaction_service.dto.TransferRequest;
import com.bank.transaction_service.entity.Transaction;
import com.bank.transaction_service.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bank.transaction_service.dto.AccountResponse;
import com.bank.transaction_service.client.AccountClient;

import java.util.List;

import java.time.LocalDateTime;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    public String transferMoney(TransferRequest request) {

        String fromAccountUrl =
                "http://localhost:8080/account-service/accounts/"
                        + request.getFromAccountId();

        String toAccountUrl =
                "http://localhost:8080/account-service/accounts/"
                        + request.getToAccountId();

        AccountResponse fromAccount =
                accountClient.getAccountById(
                        request.getFromAccountId()
                );

        AccountResponse toAccount =
                accountClient.getAccountById(
                        request.getToAccountId()
                );

        if (fromAccount.getBalance() < request.getAmount()) {
            throw new RuntimeException("Insufficient Balance");
        }

        String deductUrl =
                "http://localhost:8080/account-service/accounts/"
                        + request.getFromAccountId()
                        + "/balance?amount=-"
                        + request.getAmount();

        String creditUrl =
                "http://localhost:8080/account-service/accounts/"
                        + request.getToAccountId()
                        + "/balance?amount="
                        + request.getAmount();

        accountClient.updateBalance(
                request.getFromAccountId(),
                -request.getAmount()
        );

        accountClient.updateBalance(
                request.getToAccountId(),
                request.getAmount()
        );

        Transaction transaction = new Transaction();

        transaction.setFromAccountId(request.getFromAccountId());
        transaction.setToAccountId(request.getToAccountId());
        transaction.setAmount(request.getAmount());
        transaction.setTransactionTime(LocalDateTime.now());

        transactionRepository.save(transaction);

        return "Money Transferred Successfully";
    }

    public List<Transaction> getTransactions(Long accountId) {

        return transactionRepository
                .findByFromAccountIdOrToAccountId(
                        accountId,
                        accountId
                );
    }

    @Autowired
    private AccountClient accountClient;
}