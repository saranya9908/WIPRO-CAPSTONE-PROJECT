package com.sk.wipro.mapper;

import org.springframework.stereotype.Component;

import com.sk.wipro.dto.CustomerDto;
import com.sk.wipro.entity.Customer;

@Component
public class CustomerMapper {

    public Customer toEntity(CustomerDto dto) {
        return Customer.builder()
                .name(dto.getName())
                .email(dto.getEmail())
                .mobileNumber(dto.getMobileNumber())
                .age(dto.getAge())
                .address(dto.getAddress())
                .gender(dto.getGender())
                .accountType(dto.getAccountType())
                .build();
    }

    public CustomerDto toDto(Customer entity) {
        return CustomerDto.builder()
                .customerId(entity.getCustomerId())
                .name(entity.getName())
                .email(entity.getEmail())
                .mobileNumber(entity.getMobileNumber())
                .age(entity.getAge())
                .address(entity.getAddress())
                .gender(entity.getGender())
                .accountType(entity.getAccountType())
                .build();
    }
}