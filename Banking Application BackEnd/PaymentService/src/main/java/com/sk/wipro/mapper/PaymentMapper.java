package com.sk.wipro.mapper;

import org.springframework.stereotype.Component;

import com.sk.wipro.dto.PaymentDto;
import com.sk.wipro.entity.Payment;

@Component
public class PaymentMapper {
    public Payment toEntity(PaymentDto dto) {
        return Payment.builder()
                .fromAccountNumber(dto.getFromAccountNumber())
                .toAccountNumber(dto.getToAccountNumber())
                .amount(dto.getAmount())
                .paymentMode(dto.getPaymentMode())
                .remarks(dto.getRemarks())
                .build();
    }

    public PaymentDto toDto(Payment p) {
        return PaymentDto.builder()
                .paymentReference(p.getPaymentReference())
                .fromAccountNumber(p.getFromAccountNumber())
                .toAccountNumber(p.getToAccountNumber())
                .amount(p.getAmount())
                .paymentMode(p.getPaymentMode())
                .paymentStatus(p.getPaymentStatus())
                .transactionDate(p.getTransactionDate())
                .remarks(p.getRemarks())
                .build();
    }
}
