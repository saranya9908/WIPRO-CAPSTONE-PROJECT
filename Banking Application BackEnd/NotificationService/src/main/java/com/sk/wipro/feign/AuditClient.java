package com.sk.wipro.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.sk.wipro.dto.AuditLogRequest;

@FeignClient(name = "AUDIT-SERVICE", path = "/api/audit")
public interface AuditClient {

    @PostMapping("/logs")
    void logAction(@RequestBody AuditLogRequest auditLogRequest);

}
