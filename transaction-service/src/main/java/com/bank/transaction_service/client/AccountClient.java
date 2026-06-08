package com.bank.transaction_service.client;

import com.bank.transaction_service.dto.AccountResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "ACCOUNT-SERVICE")
public interface AccountClient {

    @GetMapping("accounts/{id}")
    AccountResponse getAccountById(
            @PathVariable Long id
    );

    @PutMapping("/account-service/accounts/{id}/balance")
    String updateBalance(
            @PathVariable Long id,
            @RequestParam Double amount
    );
}