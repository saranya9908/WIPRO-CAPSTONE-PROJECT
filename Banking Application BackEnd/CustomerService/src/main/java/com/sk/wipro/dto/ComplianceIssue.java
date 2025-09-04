package com.sk.wipro.dto;

import lombok.Data;

@Data
public class ComplianceIssue {
	
	private Long id;
    private String customerId;
    private String issueDescription;
    private String status;

}
