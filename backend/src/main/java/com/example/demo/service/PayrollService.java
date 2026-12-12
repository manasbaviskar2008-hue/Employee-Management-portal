package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Payroll;
import com.example.demo.repository.PayrollRepository;

@Service
public class PayrollService {

    private final PayrollRepository repository;

    public PayrollService(PayrollRepository repository) {
        this.repository = repository;
    }

    public Payroll savePayroll(Payroll payroll) {
        return repository.save(payroll);
    }

    public List<Payroll> getAllPayrolls() {
        return repository.findAll();
    }

    public Optional<Payroll> getPayrollById(Long id) {
        return repository.findById(id);
    }

    public void deletePayroll(Long id) {
        repository.deleteById(id);
    }
}