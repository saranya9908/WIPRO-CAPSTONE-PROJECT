package com.sk.wipro.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PaymentEvent {
    private String fromAccountNumber;
    private String toAccountNumber;
    private BigDecimal amount;
    private String paymentStatus;
    private String paymentReference;
    private LocalDateTime transactionDate;
}