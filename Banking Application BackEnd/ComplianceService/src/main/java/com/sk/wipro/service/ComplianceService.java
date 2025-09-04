package com.sk.wipro.service;

import java.util.List;

import com.sk.wipro.entity.ComplianceIssue;

public interface ComplianceService {

	ComplianceIssue createIssue(ComplianceIssue issue);

	List<ComplianceIssue> getAllIssues();

	ComplianceIssue updateStatus(Long id, String status);

}
