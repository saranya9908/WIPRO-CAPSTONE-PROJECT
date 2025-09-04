package com.sk.wipro.service;

import com.sk.wipro.dto.CustomerDto;

public interface CustomerService {

	CustomerDto createCustomer(CustomerDto dto);
    CustomerDto getCustomerWithAccounts(Long customerId);
}
