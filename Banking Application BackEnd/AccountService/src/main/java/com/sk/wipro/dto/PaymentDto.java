package com.sk.wipro.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.sk.wipro.enums.PaymentMode;
import com.sk.wipro.enums.PaymentStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentDto {
    private String paymentReference;
    private String fromAccountNumber;
    private String toAccountNumber;
    private BigDecimal amount;
    private PaymentStatus paymentStatus;
    private PaymentMode paymentMode;
    private LocalDateTime transactionDate;
    private String remarks;
}