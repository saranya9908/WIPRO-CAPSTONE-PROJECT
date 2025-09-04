package com.sk.wipro.mapper;

import org.springframework.stereotype.Component;

import com.sk.wipro.dto.AccountDto;
import com.sk.wipro.entity.Account;

@Component
public class AccountMapper {
	
	public Account toEntity(AccountDto dto) {
        return Account.builder()
                .accountNumber(dto.getAccountNumber())
                .accountStatus(dto.getAccountStatus())
                .availableBalance(dto.getAvailableBalance())
                .userId(dto.getUserId())
                .userName(dto.getUserName())
                .accountType(dto.getAccountType())
                .build();
    }

    public AccountDto toDto(Account account) {
        return AccountDto.builder()
                .accountNumber(account.getAccountNumber())
                .accountStatus(account.getAccountStatus())
                .availableBalance(account.getAvailableBalance())
                .userId(account.getUserId())
                .userName(account.getUserName())
                .accountType(account.getAccountType())
                .build();
    }

}
