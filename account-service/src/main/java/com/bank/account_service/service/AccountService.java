package com.bank.account_service.service;

import com.bank.account_service.dto.AccountRequest;
import com.bank.account_service.entity.Account;
import com.bank.account_service.repository.AccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bank.account_service.entity.Account;

@Service
public class AccountService {

    @Autowired
    private AccountRepository accountRepository;

    public String createAccount(AccountRequest request) {

        Account account = new Account();

        account.setAccountNumber(request.getAccountNumber());
        account.setAccountType(request.getAccountType());
        account.setBalance(request.getBalance());
        account.setCustomerId(request.getCustomerId());

        accountRepository.save(account);

        return "Account Created Successfully";
    }

    public Account getAccountById(Long id) {

        return accountRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Account Not Found"));
    }

    public void updateBalance(Long id, Double amount) {

        Account account = accountRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Account Not Found"));

        account.setBalance(account.getBalance() + amount);

        accountRepository.save(account);
    }
}