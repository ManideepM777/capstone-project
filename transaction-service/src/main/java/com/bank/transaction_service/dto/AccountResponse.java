package com.bank.transaction_service.dto;

import lombok.Data;

@Data
public class AccountResponse {

    private Long id;

    private String accountNumber;

    private String accountType;

    private Double balance;

    private Long customerId;
}