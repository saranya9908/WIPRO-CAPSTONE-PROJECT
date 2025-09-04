package com.sk.wipro.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.sk.wipro.dto.ComplianceIssueRequest;
import com.sk.wipro.dto.CustomerDto;
import com.sk.wipro.feign.ComplianceClient;
import com.sk.wipro.service.CustomerService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@CrossOrigin("*")
@RequestMapping("/api/v1/customers")
public class CustomerController {
	
	private final CustomerService customerService;
	
	private final ComplianceClient complianceClient;

    @PostMapping("/createCustomer")
    public ResponseEntity<CustomerDto> create(@RequestBody CustomerDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(customerService.createCustomer(dto));
    }

    @GetMapping("/getCustomer/{customerId}")
    public ResponseEntity<CustomerDto> getWithAccounts(@PathVariable Long customerId) {
        return ResponseEntity.ok(customerService.getCustomerWithAccounts(customerId));
    }
    
    @PostMapping("/raiseComplaint/{customerId}")
    public Object raiseComplaint(@PathVariable String customerId, @RequestParam String issue) {
        ComplianceIssueRequest request = new ComplianceIssueRequest();
        request.setCustomerId(customerId);
        request.setIssueDescription(issue);
        return complianceClient.raiseIssue(request);
    }

}
