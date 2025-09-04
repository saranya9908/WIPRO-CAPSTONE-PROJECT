package com.sk.wipro.service;

import java.util.List;

import com.sk.wipro.dto.AuditLogRequest;
import com.sk.wipro.entity.AuditLog;

public interface AuditService {
	
	AuditLog logAction(AuditLogRequest request);
    List<AuditLog> getAllLogs();

}
