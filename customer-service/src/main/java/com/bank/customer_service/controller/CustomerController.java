package com.bank.customer_service.controller;

import com.bank.customer_service.dto.CustomerRequest;
import com.bank.customer_service.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.bank.customer_service.entity.Customer;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping
    public String createCustomer(
            @RequestBody CustomerRequest request
    ) {

        return customerService.createCustomer(request);
    }

    @GetMapping("/{id}")
    public Customer getCustomer(
            @PathVariable Long id
    ) {

        return customerService.getCustomer(id);
    }
}