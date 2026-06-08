package com.bank.customer_service.dto;

import lombok.Data;

@Data
public class CustomerRequest {

    private String fullName;
    private String email;
    private String phoneNumber;
    private String address;
}