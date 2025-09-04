package com.sk.wipro.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sk.wipro.entity.ComplianceIssue;
import com.sk.wipro.service.ComplianceService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/compliance")
@RequiredArgsConstructor
public class ComplianceController {

	private final ComplianceService complianceService;

    @PostMapping("/createIssue")
    public ComplianceIssue submitIssue(@RequestBody ComplianceIssue issue) {
        return complianceService.createIssue(issue);
    }

    @GetMapping("/getAllIssues")
    public List<ComplianceIssue> getAllIssues() {
        return complianceService.getAllIssues();
    }

    @PutMapping("/updateIssueStatusById/{id}")
    public ComplianceIssue updateIssueStatus(@PathVariable Long id, @RequestParam String status) {
        return complianceService.updateStatus(id, status);
    }
}
