package com.bank.transaction_service.controller;

import com.bank.transaction_service.dto.TransferRequest;
import com.bank.transaction_service.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.bank.transaction_service.entity.Transaction;
import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping("/transfer")
    public String transferMoney(
            @RequestBody TransferRequest request
    ) {

        return transactionService.transferMoney(request);
    }

    @GetMapping("/{accountId}")
    public List<Transaction> getTransactions(
            @PathVariable Long accountId
    ) {

        return transactionService.getTransactions(accountId);
    }
}