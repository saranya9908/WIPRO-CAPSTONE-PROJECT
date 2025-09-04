package com.sk.wipro.dto;

import java.util.List;

import com.sk.wipro.enums.AccountType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerDto {
    private Long customerId;
    private String name;
    private String email;
    private String mobileNumber;
    private Integer age;
    private String address;
    private String gender;
    private AccountType accountType;

    private List<AccountDto> accounts;
}
