package com.bank.loan_service.client;

import com.bank.loan_service.dto.CustomerResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "API-GATEWAY")
public interface CustomerClient {

    @GetMapping("/customer-service/customers/{id}")
    CustomerResponse getCustomerById(
            @PathVariable Long id
    );
}