package com.bank.loan_service.service;

import com.bank.loan_service.dto.LoanRequest;
import com.bank.loan_service.entity.LoanApplication;
import com.bank.loan_service.repository.LoanRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.bank.loan_service.client.CustomerClient;
import com.bank.loan_service.dto.CustomerResponse;
import feign.FeignException;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class LoanService {

    @Autowired
    private LoanRepository loanRepository;

    public String applyLoan(LoanRequest request) {

        if (request.getAmount() <= 0) {
            throw new RuntimeException("Loan amount must be greater than zero");
        }

        try {

            customerClient.getCustomerById(
                    request.getCustomerId()
            );

        } catch (FeignException.NotFound ex) {

            throw new RuntimeException(
                    "Customer Not Found"
            );
        }

        LoanApplication loan = new LoanApplication();

        loan.setCustomerId(request.getCustomerId());
        loan.setAmount(request.getAmount());
        loan.setPurpose(request.getPurpose());

        if (request.getAmount() <= 500000) {

            loan.setStatus("APPROVED");

        } else if (request.getAmount() <= 2000000) {

            loan.setStatus("PENDING");

        } else {

            loan.setStatus("REJECTED");
        }

        loan.setApplicationDate(LocalDateTime.now());

        loanRepository.save(loan);

        return "Loan Application Submitted Successfully";
    }

    public List<LoanApplication> getCustomerLoans(Long customerId) {

        return loanRepository.findByCustomerId(customerId);
    }

    public LoanApplication getLoan(Long id) {

        return loanRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Loan Application Not Found"));
    }

    public String approveLoan(Long id) {

        LoanApplication loan =
                loanRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Loan Not Found"));

        loan.setStatus("APPROVED");

        loanRepository.save(loan);

        return "Loan Approved Successfully";
    }

    public String rejectLoan(Long id) {

        LoanApplication loan =
                loanRepository.findById(id)
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Loan Not Found"));

        loan.setStatus("REJECTED");

        loanRepository.save(loan);

        return "Loan Rejected Successfully";
    }

    @Autowired
    private CustomerClient customerClient;
}