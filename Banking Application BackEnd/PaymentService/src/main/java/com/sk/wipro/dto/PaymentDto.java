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
    private String fromAccountNumber;
    private String toAccountNumber;
    private BigDecimal amount;
    private PaymentMode paymentMode;
    private String remarks;

    // Response fields
    private String paymentReference;
    private PaymentStatus paymentStatus;
    private LocalDateTime transactionDate;
}