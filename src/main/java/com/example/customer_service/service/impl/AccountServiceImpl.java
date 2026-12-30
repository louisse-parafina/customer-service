package com.example.customer_service.service.impl;

import com.example.customer_service.dto.request.CreateAccountReq;
import com.example.customer_service.dto.response.AccountDetailsResp;
import com.example.customer_service.dto.response.CreateAccountResp;
import com.example.customer_service.dto.response.CustomerInquiryResp;
import com.example.customer_service.entity.Customer;
import com.example.customer_service.entity.CustomerAccount;
import com.example.customer_service.repository.CustomerAccountRepository;
import com.example.customer_service.repository.CustomerRepository;
import com.example.customer_service.service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import javax.transaction.Transactional;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpl implements AccountService {

    private final CustomerRepository customerRepository;
    private final CustomerAccountRepository customerAccountRepository;

    public AccountServiceImpl(CustomerRepository customerRepository,
                              CustomerAccountRepository customerAccountRepository){
        this.customerRepository = customerRepository;
        this.customerAccountRepository = customerAccountRepository;
    }

    @Transactional
    public CreateAccountResp createAccount(CreateAccountReq req){
        Customer customer = Customer.builder()
                .customerName(req.getCustomerName())
                .customerMobile(req.getCustomerMobile())
                .customerEmail(req.getCustomerEmail())
                .address1(req.getAddress1())
                .address2(req.getAddress2())
                .build();

        Customer saveCustomer = customerRepository.save(customer);

        CustomerAccount account = CustomerAccount.builder()
                .accountType(req.getAccountType())
                .availableBalance(BigDecimal.ZERO)
                .customer(saveCustomer)
                .build();

        customerAccountRepository.save(account);

        return CreateAccountResp.builder()
                .customerNumber(saveCustomer.getCustomerNumber())
                .transactionStatusCode(201)
                .transactionStatusDescription("Customer account created")
                .build();
    }

    public CustomerInquiryResp getAccountDetails (Long customerNumber){

        Customer customer = customerRepository.findById(customerNumber)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Customer not found"));

        List<AccountDetailsResp> accounts = customerAccountRepository
                .findByCustomer_CustomerNumber(customerNumber)
                .stream()
                .map(account -> new AccountDetailsResp(
                        account.getAccountNumber(),
                        account.getAccountType().getDescription(),
                        account.getAvailableBalance()
                ))
                .collect(Collectors.toList());

        return CustomerInquiryResp.builder()
                .customerNumber(customer.getCustomerNumber())
                .customerName(customer.getCustomerName())
                .customerMobile(customer.getCustomerMobile())
                .customerEmail(customer.getCustomerEmail())
                .address1(customer.getAddress1())
                .address2(customer.getAddress2())
                .savings(accounts)
                .transactionStatusCode(302)
                .transactionStatusDescription("Customer Account found")
                .build();
    }
}
