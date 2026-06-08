package com.bank.account_service.dto;

import lombok.Data;

@Data
public class AccountRequest {

    private String accountNumber;

    private String accountType;

    private Double balance;

    private Long customerId;
}