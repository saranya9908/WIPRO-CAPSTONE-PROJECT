package com.sk.wipro.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.sk.wipro.dto.AuditLogRequest;
import com.sk.wipro.dto.PaymentDto;
import com.sk.wipro.entity.Payment;
import com.sk.wipro.enums.PaymentStatus;
import com.sk.wipro.feign.AuditClient;
import com.sk.wipro.mapper.PaymentMapper;
import com.sk.wipro.repository.PaymentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {
    private final PaymentRepository repo;
    private final PaymentMapper mapper;
    private final AuditClient auditClient;

    @Override
    public PaymentDto createPayment(PaymentDto dto) {
        Payment p = mapper.toEntity(dto);
        p.setPaymentReference(UUID.randomUUID().toString());
        p.setPaymentStatus(PaymentStatus.PENDING);
        p.setTransactionDate(LocalDateTime.now());
        p = repo.save(p);
        p.setPaymentStatus(PaymentStatus.COMPLETED); // Assuming sync success
        
     // Audit log after payment creation
        auditClient.logAction(new AuditLogRequest(
            "PaymentService",
            "Create Payment",
            "Created payment with reference " + p.getPaymentReference() + 
            " from account " + p.getFromAccountNumber() + 
            " to account " + p.getToAccountNumber() + 
            " amount " + p.getAmount()
        ));
        
        return mapper.toDto(p);
    }

    @Override
    public List<PaymentDto> getPaymentsByAccount(String accountNumber) {
        List<Payment> list = repo.findByFromAccountNumber(accountNumber);
        list.addAll(repo.findByToAccountNumber(accountNumber));
        
     // Optional: Audit log for fetching payments
//        auditClient.logAction(new AuditLogRequest(
//            "PaymentService",
//            "Get Payments",
//            "Fetched payments for account number " + accountNumber
//        ));
        
        
        return list.stream().map(mapper::toDto).collect(Collectors.toList());
    }
}
