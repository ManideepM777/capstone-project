package com.bank.loan_service.controller;

import com.bank.loan_service.dto.LoanRequest;
import com.bank.loan_service.entity.LoanApplication;
import com.bank.loan_service.service.LoanService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/loans")
public class LoanController {

    @Autowired
    private LoanService loanService;

    @PostMapping("/apply")
    public String applyLoan(
            @RequestBody LoanRequest request
    ) {
        return loanService.applyLoan(request);
    }

    @GetMapping("/{id}")
    public LoanApplication getLoan(
            @PathVariable Long id
    ) {
        return loanService.getLoan(id);
    }

    @GetMapping("/customer/{customerId}")
    public List<LoanApplication> getCustomerLoans(
            @PathVariable Long customerId
    ) {
        return loanService.getCustomerLoans(customerId);
    }

    @PutMapping("/{id}/approve")
    public String approveLoan(
            @PathVariable Long id
    ) {

        return loanService.approveLoan(id);
    }

    @PutMapping("/{id}/reject")
    public String rejectLoan(
            @PathVariable Long id
    ) {

        return loanService.rejectLoan(id);
    }

}