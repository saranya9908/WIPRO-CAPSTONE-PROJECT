package com.sk.wipro.feign;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.sk.wipro.dto.AccountDto;

@FeignClient(name = "ACCOUNT-SERVICE", path = "/api/v1/accounts")
public interface AccountClient {
	@GetMapping("/getByUserId/{userId}")
    List<AccountDto> getAccountsByUserId(@PathVariable Long userId);
    
    
}