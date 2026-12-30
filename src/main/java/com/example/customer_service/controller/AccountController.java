package com.example.customer_service.controller;

import com.example.customer_service.dto.request.CreateAccountReq;
import com.example.customer_service.dto.response.CreateAccountResp;
import com.example.customer_service.dto.response.CustomerInquiryResp;
import com.example.customer_service.service.AccountService;
import com.example.customer_service.service.impl.AccountServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/api/v1/account")
@Validated
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public ResponseEntity<CreateAccountResp> createAccount(
            @Valid @RequestBody CreateAccountReq req){
        CreateAccountResp resp = accountService.createAccount(req);

        return ResponseEntity.status(HttpStatus.CREATED).body(resp);
    }

    @GetMapping("/{customerNumber}")
    public ResponseEntity<CustomerInquiryResp> getAccountDetails(
            @PathVariable Long customerNumber
    ){
        CustomerInquiryResp resp = accountService.getAccountDetails(customerNumber);

        return ResponseEntity.status(HttpStatus.FOUND).body(resp);
    }
}
