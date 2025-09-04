package com.sk.wipro.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sk.wipro.dto.PaymentDto;
import com.sk.wipro.service.PaymentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/payments")
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentService service;

    @PostMapping("/createPayment")
    public ResponseEntity<PaymentDto> create(@RequestBody PaymentDto dto) {
        return new ResponseEntity<>(service.createPayment(dto), HttpStatus.CREATED);
    }

    @GetMapping("/getPaymentsByAccount/{accountNumber}")
    public ResponseEntity<List<PaymentDto>> getByAccount(@PathVariable String accountNumber) {
        return ResponseEntity.ok(service.getPaymentsByAccount(accountNumber));
    }
}
