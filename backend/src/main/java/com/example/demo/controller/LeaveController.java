package com.example.demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.example.demo.dto.LeaveRequest;
import com.example.demo.dto.LeaveStatusRequest;
import com.example.demo.entity.Leave;
import com.example.demo.service.LeaveService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/leaves")
public class LeaveController {

    private final LeaveService leaveService;

    public LeaveController(LeaveService leaveService) {
        this.leaveService = leaveService;
    }

    // Any logged-in user: apply for leave
    @PostMapping
    public ResponseEntity<Leave> applyLeave(
            @Valid @RequestBody LeaveRequest request,
            Authentication authentication) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(leaveService.applyLeave(authentication.getName(), request));
    }

    // Admin only: all leave requests
    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<Leave>> getAllLeaves() {
        return ResponseEntity.ok(leaveService.getAllLeaves());
    }

    // Any logged-in user: their own leaves
    @GetMapping("/my")
    public ResponseEntity<List<Leave>> getMyLeaves(Authentication authentication) {
        return ResponseEntity.ok(leaveService.getMyLeaves(authentication.getName()));
    }

    // Admin, or the owner of the leave
    @GetMapping("/{id}")
    public ResponseEntity<Leave> getLeaveById(
            @PathVariable Long id,
            Authentication authentication) {

        return ResponseEntity.ok(
                leaveService.getLeave(id, authentication.getName(), isAdmin(authentication)));
    }

    // Admin only: approve or reject
    @PutMapping("/{id}/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Leave> decideLeave(
            @PathVariable Long id,
            @Valid @RequestBody LeaveStatusRequest request) {

        return ResponseEntity.ok(leaveService.decide(id, request.getStatus()));
    }

    // Owner only: cancel a pending leave
    @PutMapping("/{id}/cancel")
    public ResponseEntity<Leave> cancelLeave(
            @PathVariable Long id,
            Authentication authentication) {

        return ResponseEntity.ok(leaveService.cancel(id, authentication.getName()));
    }

    private boolean isAdmin(Authentication authentication) {
        return authentication.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
    }
}