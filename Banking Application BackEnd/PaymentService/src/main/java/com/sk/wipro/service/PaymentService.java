package com.sk.wipro.service;

import java.util.List;

import com.sk.wipro.dto.PaymentDto;

public interface PaymentService {
	
	PaymentDto createPayment(PaymentDto dto);
    List<PaymentDto> getPaymentsByAccount(String accountNumber);

}
