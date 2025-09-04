package com.sk.wipro.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuditLogRequest {
	
	private String serviceName;
    private String action;
    private String details;

}

