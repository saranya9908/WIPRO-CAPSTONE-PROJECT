package com.sk.wipro.service;

import java.util.List;

import com.sk.wipro.dto.AccountDto;

public interface AccountService {

	AccountDto createAccount(AccountDto dto);
    AccountDto getByAccountNumber(String accountNumber);
    List<AccountDto> getByUserId(Long userId);

}
