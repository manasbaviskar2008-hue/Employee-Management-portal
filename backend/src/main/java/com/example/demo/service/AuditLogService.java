package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.demo.entity.AuditLog;
import com.example.demo.repository.AuditLogRepository;

@Service
public class AuditLogService {

    private final AuditLogRepository repository;

    public AuditLogService(AuditLogRepository repository) {
        this.repository = repository;
    }

    public AuditLog saveAuditLog(AuditLog auditLog) {
        return repository.save(auditLog);
    }

    public List<AuditLog> getAllAuditLogs() {
        return repository.findAll();
    }

    public Optional<AuditLog> getAuditLogById(Long id) {
        return repository.findById(id);
    }

    public void deleteAuditLog(Long id) {
        repository.deleteById(id);
    }
}