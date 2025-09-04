package com.sk.wipro.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.sk.wipro.dto.AccountDto;
import com.sk.wipro.dto.AuditLogRequest;
import com.sk.wipro.dto.CustomerDto;
import com.sk.wipro.entity.Customer;
import com.sk.wipro.exception.ResourceNotFound;
import com.sk.wipro.feign.AccountClient;
import com.sk.wipro.feign.AuditClient;
import com.sk.wipro.mapper.CustomerMapper;
import com.sk.wipro.repository.CustomerRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {
	
	private final CustomerRepository repo;
    private final CustomerMapper mapper;
    private final AccountClient accountClient;
    private final AuditClient auditClient;

    @Override
    public CustomerDto createCustomer(CustomerDto dto) {
        Customer cust = mapper.toEntity(dto);
        cust = repo.save(cust);
        
        // Audit log after customer creation
        auditClient.logAction(new AuditLogRequest(
            "CustomerService",
            "Create Customer",
            "Created customer with id " + cust.getCustomerId() + " and name " + cust.getName()
        ));
        
        
        return mapper.toDto(cust);
    }

    @Override
    public CustomerDto getCustomerWithAccounts(Long customerId) {
        Customer cust = repo.findById(customerId)
                .orElseThrow(() -> new ResourceNotFound("Customer not found"));
        List<AccountDto> accounts = accountClient.getAccountsByUserId(customerId);
        CustomerDto result = mapper.toDto(cust);
        result.setAccounts(accounts);
        
     // Optionally audit customer data retrieval
//        auditClient.logAction(new AuditLogRequest(
//            "CustomerService",
//            "Get Customer Details",
//            "Fetched details for customer id " + customerId
//        ));
        
        return result;
    }
}


