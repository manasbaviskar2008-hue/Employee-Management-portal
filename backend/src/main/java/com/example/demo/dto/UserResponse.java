package com.example.demo.dto;

import com.example.demo.entity.User;

// Safe view of a user: never includes the password
public class UserResponse {

    private Long id;
    private String employeeId;
    private String name;
    private String email;
    private String phone;
    private String role;

    public UserResponse() {
    }

    public static UserResponse from(User user) {
        UserResponse r = new UserResponse();
        r.id = user.getId();
        r.employeeId = user.getEmployeeId();
        r.name = user.getName();
        r.email = user.getEmail();
        r.phone = user.getPhone();
        r.role = user.getRole().name();
        return r;
    }

    public Long getId() { return id; }
    public String getEmployeeId() { return employeeId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getRole() { return role; }
}