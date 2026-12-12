package com.example.demo.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;

public class TaskRequest {

    @NotBlank(message = "Task title is required")
    private String title;

    private String description;

    private LocalDate assignedDate;

    private LocalDate deadline;

    @NotBlank(message = "Status is required")
    private String status;

    public TaskRequest() {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getAssignedDate() {
        return assignedDate;
    }

    public void setAssignedDate(LocalDate assignedDate) {
        this.assignedDate = assignedDate;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}