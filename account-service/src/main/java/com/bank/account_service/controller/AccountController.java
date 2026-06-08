package com.bank.account_service.controller;

import com.bank.account_service.dto.AccountRequest;
import com.bank.account_service.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.bank.account_service.entity.Account;

@RestController
@RequestMapping("/accounts")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @PostMapping
    public String createAccount(
            @RequestBody AccountRequest request
    ) {

        return accountService.createAccount(request);
    }

    @GetMapping("/{id}")
    public Account getAccountById(@PathVariable Long id) {

        return accountService.getAccountById(id);
    }

    @PutMapping("/{id}/balance")
    public String updateBalance(
            @PathVariable Long id,
            @RequestParam Double amount
    ) {

        accountService.updateBalance(id, amount);

        return "Balance Updated";
    }
}