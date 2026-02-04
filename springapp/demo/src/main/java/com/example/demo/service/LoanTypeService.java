package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.LoanType;
import com.example.demo.repository.LoanTypeRepository;

@Service
public class LoanTypeService {

    private final LoanTypeRepository repository;

    public LoanTypeService(LoanTypeRepository repository) {
        this.repository = repository;
    }

    public LoanType saveLoanType(LoanType loanType) {
        return repository.save(loanType);
    }

    public List<LoanType> getAllLoanTypes() {
        return repository.findAll();
    }
}
