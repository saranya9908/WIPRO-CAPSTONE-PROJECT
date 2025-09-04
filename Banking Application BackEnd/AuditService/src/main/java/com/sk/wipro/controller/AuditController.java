package com.sk.wipro.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sk.wipro.dto.AuditLogRequest;
import com.sk.wipro.entity.AuditLog;
import com.sk.wipro.service.AuditService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/audit")
@RequiredArgsConstructor
public class AuditController {

    private final AuditService auditService;

    @PostMapping("/logs")
    public ResponseEntity<AuditLog> log(@RequestBody AuditLogRequest request) {
        return ResponseEntity.ok(auditService.logAction(request));
    }

    @GetMapping
    public List<AuditLog> getAllLogs() {
        return auditService.getAllLogs();
    }
}
