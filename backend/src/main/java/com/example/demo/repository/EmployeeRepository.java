package com.example.demo.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    boolean existsByEmail(String email);

    boolean existsByEmployeeId(String employeeId);

    // Finds the employee record linked to a login account
    @Query("select u.employee from User u where u.email = :email")
    Optional<Employee> findByUserEmail(@Param("email") String email);
}