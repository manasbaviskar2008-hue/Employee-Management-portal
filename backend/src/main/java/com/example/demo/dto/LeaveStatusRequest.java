package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;

public class LeaveStatusRequest {

    @NotBlank(message = "Status is required")
    private String status;

    public LeaveStatusRequest() {
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}