package com.sk.wipro.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.sk.wipro.dto.AuditLogRequest;
import com.sk.wipro.entity.AuditLog;
import com.sk.wipro.repository.AuditLogRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuditServiceImpl implements AuditService {

    private final AuditLogRepository repository;

    @Override
    public AuditLog logAction(AuditLogRequest request) {
        AuditLog log = AuditLog.builder()
                .serviceName(request.getServiceName())
                .action(request.getAction())
                .details(request.getDetails())
                .timestamp(LocalDateTime.now())
                .build();
        return repository.save(log);
    }

    @Override
    public List<AuditLog> getAllLogs() {
        return repository.findAll();
    }
}
