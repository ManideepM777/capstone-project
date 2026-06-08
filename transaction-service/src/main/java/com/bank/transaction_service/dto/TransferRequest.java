package com.bank.transaction_service.dto;

import lombok.Data;

@Data
public class TransferRequest {

    private Long fromAccountId;

    private Long toAccountId;

    private Double amount;
}