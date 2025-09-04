package com.sk.wipro.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.sk.wipro.dto.PaymentDto;

@FeignClient(name = "PAYMENT-SERVICE", path = "/api/v1/payments")
public interface PaymentClient {
	@GetMapping("/getPaymentsByAccount/{accountNumber}")
    List<PaymentDto> getPaymentsByAccount(@PathVariable("accountNumber") String accountNumber);
}
