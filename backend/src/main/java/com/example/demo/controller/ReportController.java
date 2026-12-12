package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    @GetMapping("/health")
    public ResponseEntity<String> reportHealth() {
        return ResponseEntity.ok("Report module is ready");
    }
}