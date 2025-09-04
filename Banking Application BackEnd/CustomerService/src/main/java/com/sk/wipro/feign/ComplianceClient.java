package com.sk.wipro.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.sk.wipro.dto.ComplianceIssue;
import com.sk.wipro.dto.ComplianceIssueRequest;

@FeignClient(name = "COMPLIANCE-SERVICE", path = "/api/v1/compliance")
public interface ComplianceClient {

	@PostMapping("/createIssue")
    ComplianceIssue raiseIssue(@RequestBody ComplianceIssueRequest request);

    @GetMapping("/getAllIssues")
    List<ComplianceIssue> getAllIssues();

}
