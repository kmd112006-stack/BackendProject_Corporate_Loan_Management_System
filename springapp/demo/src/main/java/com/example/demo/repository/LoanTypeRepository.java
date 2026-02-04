package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.model.LoanType;

public interface LoanTypeRepository extends JpaRepository<LoanType, Long> {
}
