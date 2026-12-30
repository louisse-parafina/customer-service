package com.example.customer_service.service;

import com.example.customer_service.dto.request.CreateAccountReq;
import com.example.customer_service.dto.response.CreateAccountResp;
import com.example.customer_service.dto.response.CustomerInquiryResp;
import com.example.customer_service.entity.Customer;
import com.example.customer_service.entity.CustomerAccount;
import com.example.customer_service.enums.AccountType;
import com.example.customer_service.repository.CustomerAccountRepository;
import com.example.customer_service.repository.CustomerRepository;
import com.example.customer_service.service.impl.AccountServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AccountServiceImplTest {

    @Mock
    private CustomerRepository customerRepository;

    @Mock
    private CustomerAccountRepository customerAccountRepository;

    @InjectMocks
    private AccountServiceImpl accountServiceImpl;


    // createAccount_savingsAccount_success
    @Test
    void createAccount_saveSavingsCustomerAndAccount(){
        CreateAccountReq req = new CreateAccountReq();
        req.setCustomerName("Test Savings Customer");
        req.setCustomerMobile("09171234567");
        req.setCustomerEmail("test@example.com");
        req.setAddress1("Test Address");
        req.setAddress2("Unit 1");
        req.setAccountType(AccountType.S);

        Customer savedCustomer = Customer.builder()
                .customerNumber(1L)
                .build();

        when(customerRepository.save(any(Customer.class)))
                .thenReturn(savedCustomer);

        ArgumentCaptor<Customer> customerCaptor = ArgumentCaptor.forClass(Customer.class);
        ArgumentCaptor<CustomerAccount> accountCaptor = ArgumentCaptor.forClass(CustomerAccount.class);

        CreateAccountResp resp = accountServiceImpl.createAccount(req);

        verify(customerRepository, times(1))
                .save(customerCaptor.capture());
        verify(customerAccountRepository, times(1))
                .save(accountCaptor.capture());

        assertEquals(1L, resp.getCustomerNumber());
        assertEquals(201, resp.getTransactionStatusCode());
        assertEquals("Customer account created", resp.getTransactionStatusDescription());

        Customer savedDetails = customerCaptor.getValue();

        assertEquals("Test Savings Customer", savedDetails.getCustomerName());
        assertEquals("09171234567", savedDetails.getCustomerMobile());
        assertEquals("test@example.com", savedDetails.getCustomerEmail());
        assertEquals("Test Address", savedDetails.getAddress1());
        assertEquals("Unit 1", savedDetails.getAddress2());

        CustomerAccount savedAccount = accountCaptor.getValue();

        assertEquals(AccountType.S, savedAccount.getAccountType());
        assertEquals(BigDecimal.ZERO, savedAccount.getAvailableBalance());
        assertEquals(savedCustomer, savedAccount.getCustomer());
    }

    // createAccount_checkingAccount_success
    @Test
    void createAccount_saveCheckingCustomerAndAccount(){
        CreateAccountReq req = new CreateAccountReq();
        req.setCustomerName("Test Checking Customer");
        req.setCustomerMobile("09171234567");
        req.setCustomerEmail("test@example.com");
        req.setAddress1("Test Address");
        req.setAddress2("Unit 1");
        req.setAccountType(AccountType.C);

        Customer savedCustomer = Customer.builder()
                .customerNumber(1L)
                .build();

        when(customerRepository.save(any(Customer.class)))
                .thenReturn(savedCustomer);

        ArgumentCaptor<Customer> customerCaptor = ArgumentCaptor.forClass(Customer.class);
        ArgumentCaptor<CustomerAccount> accountCaptor = ArgumentCaptor.forClass(CustomerAccount.class);

        CreateAccountResp resp = accountServiceImpl.createAccount(req);

        verify(customerRepository, times(1))
                .save(customerCaptor.capture());
        verify(customerAccountRepository, times(1))
                .save(accountCaptor.capture());

        assertEquals(1L, resp.getCustomerNumber());
        assertEquals(201, resp.getTransactionStatusCode());
        assertEquals("Customer account created", resp.getTransactionStatusDescription());

        Customer savedDetails = customerCaptor.getValue();

        assertEquals("Test Checking Customer", savedDetails.getCustomerName());
        assertEquals("09171234567", savedDetails.getCustomerMobile());
        assertEquals("test@example.com", savedDetails.getCustomerEmail());
        assertEquals("Test Address", savedDetails.getAddress1());
        assertEquals("Unit 1", savedDetails.getAddress2());

        CustomerAccount savedAccount = accountCaptor.getValue();

        assertEquals(AccountType.C, savedAccount.getAccountType());
        assertEquals(BigDecimal.ZERO, savedAccount.getAvailableBalance());
        assertEquals(savedCustomer, savedAccount.getCustomer());
    }

    @Test
    void getAccountDetails_existingCustomer_success(){
        Long customerNumber = 1L;

        Customer customer = Customer.builder()
                .customerNumber(customerNumber)
                .customerName("Test Customer")
                .customerMobile("09171234567")
                .customerEmail("test@example.com")
                .address1("Test Address")
                .address2("Unit 1")
                .build();

        CustomerAccount account = CustomerAccount.builder()
                .accountNumber(1L)
                .accountType(AccountType.S)
                .availableBalance(new BigDecimal("500.00"))
                .customer(customer)
                .build();

        when(customerRepository.findById(customerNumber))
                .thenReturn(Optional.of(customer));

        when(customerAccountRepository.findByCustomer_CustomerNumber(customerNumber))
                .thenReturn(java.util.Collections.singletonList(account));

        CustomerInquiryResp resp = accountServiceImpl.getAccountDetails(customerNumber);

        assertEquals(customerNumber, resp.getCustomerNumber());
        assertEquals("Test Customer", resp.getCustomerName());
        assertEquals("09171234567", resp.getCustomerMobile());
        assertEquals("test@example.com", resp.getCustomerEmail());
        assertEquals("Test Address", resp.getAddress1());
        assertEquals("Unit 1", resp.getAddress2());

        assertEquals(1, resp.getSavings().size());
        assertEquals(1L, resp.getSavings().get(0).getAccountNumber());
        assertEquals("Savings", resp.getSavings().get(0).getAccountType());
        assertEquals(new BigDecimal("500.00"), resp.getSavings().get(0).getAvailableBalance());

        assertEquals(302, resp.getTransactionStatusCode());
        assertEquals("Customer Account found", resp.getTransactionStatusDescription());

        verify(customerRepository, times(1)).findById(customerNumber);
        verify(customerAccountRepository, times(1)).findByCustomer_CustomerNumber(customerNumber);

    }

    @Test
    void getAccountDetails_customerNotFound_throwsException(){
        Long customerNumber = 100L;

        when(customerRepository.findById(customerNumber))
                .thenReturn(Optional.empty());

        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> accountServiceImpl.getAccountDetails(customerNumber)
        );

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatus());
        assertEquals("404 NOT_FOUND \"Customer not found\"",
                exception.getMessage());

        verify(customerRepository, times(1))
                .findById(customerNumber);

        verify(customerAccountRepository, never())
                .findByCustomer_CustomerNumber(anyLong());
    }

}