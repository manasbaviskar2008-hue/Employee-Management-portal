package com.example.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Payroll;

public interface PayrollRepository extends JpaRepository<Payroll, Long> {

}	