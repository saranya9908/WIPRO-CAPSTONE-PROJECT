package com.sk.wipro.dto;

import lombok.Data;

@Data
public class AuditLogRequest {
    private String serviceName;
    private String action;
    private String details;
}
