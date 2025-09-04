package com.sk.wipro.dto;

import lombok.Data;

@Data
public class ComplianceIssueRequest {
	private Long id;
    private String customerId;
    private String issueDescription;
    private String status;
}
