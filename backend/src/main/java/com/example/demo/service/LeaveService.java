package com.example.demo.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.demo.dto.LeaveRequest;
import com.example.demo.entity.Employee;
import com.example.demo.entity.Leave;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.repository.LeaveRepository;

@Service
public class LeaveService {

    private static final List<String> DECISIONS = List.of("APPROVED", "REJECTED");

    private final LeaveRepository leaveRepository;
    private final EmployeeRepository employeeRepository;

    public LeaveService(LeaveRepository leaveRepository,
                        EmployeeRepository employeeRepository) {
        this.leaveRepository = leaveRepository;
        this.employeeRepository = employeeRepository;
    }

    public Leave applyLeave(String email, LeaveRequest request) {
        if (request.getEndDate().isBefore(request.getStartDate())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "End date cannot be before start date");
        }

        Leave leave = new Leave();
        leave.setStartDate(request.getStartDate());
        leave.setEndDate(request.getEndDate());
        leave.setLeaveType(request.getLeaveType());
        leave.setReason(request.getReason());
        leave.setStatus("PENDING"); // employees can never choose the status
        leave.setEmployee(findEmployee(email));

        return leaveRepository.save(leave);
    }

    public List<Leave> getAllLeaves() {
        return leaveRepository.findAll();
    }

    public List<Leave> getMyLeaves(String email) {
        return leaveRepository.findByEmployeeId(findEmployee(email).getId());
    }

    public Leave getLeave(Long id, String email, boolean isAdmin) {
        Leave leave = findLeave(id);

        if (!isAdmin) {
            checkOwner(leave, email);
        }

        return leave;
    }

    public Leave decide(Long id, String status) {
        String decision = status.trim().toUpperCase();

        if (!DECISIONS.contains(decision)) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Status must be APPROVED or REJECTED");
        }

        Leave leave = findLeave(id);

        if (!"PENDING".equals(leave.getStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Only pending leaves can be approved or rejected");
        }

        leave.setStatus(decision);
        return leaveRepository.save(leave);
    }

    public Leave cancel(Long id, String email) {
        Leave leave = findLeave(id);
        checkOwner(leave, email);

        if (!"PENDING".equals(leave.getStatus())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT, "Only pending leaves can be cancelled");
        }

        leave.setStatus("CANCELLED");
        return leaveRepository.save(leave);
    }

    private Employee findEmployee(String email) {
        return employeeRepository.findByUserEmail(email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "No employee record linked to this account"));
    }

    private Leave findLeave(Long id) {
        return leaveRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Leave request not found"));
    }

    private void checkOwner(Leave leave, String email) {
        Employee me = findEmployee(email);

        if (!leave.getEmployee().getId().equals(me.getId())) {
            throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN, "You can only access your own leave requests");
        }
    }
}