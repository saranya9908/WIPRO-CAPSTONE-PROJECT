package com.sk.wipro.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sk.wipro.entity.Payment;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByFromAccountNumber(String accountNumber);
    List<Payment> findByToAccountNumber(String accountNumber);

}
