package com.example.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.model.LoanType;
import com.example.demo.service.LoanTypeService;

@RestController
@RequestMapping("/loan-types")
public class LoanTypeController {

    private final LoanTypeService service;

    public LoanTypeController(LoanTypeService service) {
        this.service = service;
    }

    @PostMapping
    public LoanType addLoanType(@RequestBody LoanType loanType) {
        return service.saveLoanType(loanType);
    }

    @GetMapping
    public List<LoanType> getAllLoanTypes() {
        return service.getAllLoanTypes();
    }
}
