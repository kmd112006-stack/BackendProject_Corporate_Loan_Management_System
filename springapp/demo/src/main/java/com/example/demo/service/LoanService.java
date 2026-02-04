package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.demo.model.Loan;
import com.example.demo.repository.LoanRepository;

@Service
public class LoanService {

    private final LoanRepository repository;

    public LoanService(LoanRepository repository) {
        this.repository = repository;
    }

    public Loan saveLoan(Loan loan) {
        return repository.save(loan);
    }

    public List<Loan> getAllLoans() {
        return repository.findAll();
    }

    public List<Loan> getLoansByStatus(String status) {
        return repository.findByStatus(status);
    }
}
