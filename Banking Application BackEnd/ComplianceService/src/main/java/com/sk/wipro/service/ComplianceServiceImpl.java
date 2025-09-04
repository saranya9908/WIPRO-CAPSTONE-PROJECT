package com.sk.wipro.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sk.wipro.dto.AuditLogRequest;
import com.sk.wipro.entity.ComplianceIssue;
import com.sk.wipro.feign.AuditClient;
import com.sk.wipro.repository.ComplianceRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ComplianceServiceImpl implements ComplianceService {

	private final ComplianceRepository repository;
	private final AuditClient auditClient;

    public ComplianceIssue createIssue(ComplianceIssue issue) {
        issue.setStatus("PENDING");
        ComplianceIssue savedIssue = repository.save(issue);

        // Audit log after creating issue
        auditClient.logAction(new AuditLogRequest(
            "ComplianceService",
            "Create Compliance Issue",
            "Created compliance issue with id " + savedIssue.getId() + " for customer " + savedIssue.getCustomerId()
        ));

        return savedIssue;
    }

    public List<ComplianceIssue> getAllIssues() {
        return repository.findAll();
    }

    public ComplianceIssue updateStatus(Long id, String status) {
        ComplianceIssue issue = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Issue not found with id: " + id));
        issue.setStatus(status);
        ComplianceIssue updatedIssue = repository.save(issue);

        // Audit log after updating status
        auditClient.logAction(new AuditLogRequest(
            "ComplianceService",
            "Update Compliance Issue Status",
            "Updated compliance issue id " + updatedIssue.getId() + " status to " + status
        ));

        return updatedIssue;
    }
}
