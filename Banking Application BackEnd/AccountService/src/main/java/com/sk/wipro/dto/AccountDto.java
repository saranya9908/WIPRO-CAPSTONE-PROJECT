package com.sk.wipro.dto;

import java.math.BigDecimal;
import java.util.List;

import com.sk.wipro.enums.AccountStatus;
import com.sk.wipro.enums.AccountType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AccountDto {

	private String accountNumber;
    private AccountStatus accountStatus;
    private BigDecimal availableBalance;
    private Long userId;
    private String userName;
    private AccountType accountType;
    
    private List<PaymentDto> payments;
    
}
