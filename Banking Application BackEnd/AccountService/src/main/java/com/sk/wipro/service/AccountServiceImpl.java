package com.sk.wipro.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;


import org.springframework.stereotype.Service;

import com.sk.wipro.dto.AccountDto;
import com.sk.wipro.dto.AuditLogRequest;
import com.sk.wipro.entity.Account;
import com.sk.wipro.enums.AccountStatus;
import com.sk.wipro.exception.ResourceNotFound;
import com.sk.wipro.feign.AuditClient;
import com.sk.wipro.feign.PaymentClient;
import com.sk.wipro.mapper.AccountMapper;
import com.sk.wipro.repository.AccountRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

	private final AccountRepository accountRepository;
    private final AccountMapper mapper;
    private final PaymentClient paymentClient;
    private final AuditClient auditClient;

    @Override
    public AccountDto createAccount(AccountDto dto) {
        Account account = mapper.toEntity(dto);
        account.setAccountNumber("ACC" + UUID.randomUUID().toString().substring(0, 8));
        account.setAccountStatus(AccountStatus.PENDING);
        account.setAvailableBalance(BigDecimal.ZERO);
        account = accountRepository.save(account);
        
     // Audit log after saving the account
        auditClient.logAction(
            new AuditLogRequest(
                "AccountService",
                "Create Account",
                "Created account " + account.getAccountNumber() + " for user " + account.getUserId()
            )
        );
        
        return mapper.toDto(account);
    }

    @Override
    public AccountDto getByAccountNumber(String accountNumber) {
        AccountDto dto = accountRepository.findByAccountNumber(accountNumber)
            .map(mapper::toDto)
            .orElseThrow(() -> new ResourceNotFound("Account not found"));
        dto.setPayments(paymentClient.getPaymentsByAccount(accountNumber));
        return dto;
    }

    @Override
    public List<AccountDto> getByUserId(Long userId) {
        return accountRepository.findByUserId(userId).stream()
                .map(mapper::toDto)
                .collect(Collectors.toList());
    }
}
