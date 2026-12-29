package com.example.customer_service.controller;

import com.example.customer_service.dto.request.CreateAccountReq;
import com.example.customer_service.dto.response.AccountDetailsResp;
import com.example.customer_service.dto.response.CreateAccountResp;
import com.example.customer_service.dto.response.CustomerInquiryResp;
import com.example.customer_service.exception.GlobalExceptionHandler;
import com.example.customer_service.service.AccountService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.Collections;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(MockitoExtension.class)
class AccountControllerTest {

    @Mock
    private AccountService accountService;

    @InjectMocks
    private AccountController accountController;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders
                .standaloneSetup(accountController)
                .setControllerAdvice(new GlobalExceptionHandler())
                .build();
    }

    @Test
    void createAccount_validRequest_returnsCreated() throws Exception {
        CreateAccountResp response = CreateAccountResp.builder()
                .customerNumber(1L)
                .transactionStatusCode(201)
                .transactionStatusDescription("Customer account created")
                .build();

        when(accountService.createAccount(any(CreateAccountReq.class)))
                .thenReturn(response);

        String requestJson = "{"
                + "\"customerName\":\"Test Customer\","
                + "\"customerMobile\":\"09171234567\","
                + "\"customerEmail\":\"test@example.com\","
                + "\"address1\":\"Test Address\","
                + "\"address2\":\"Unit 1\","
                + "\"accountType\":\"S\""
                + "}";

        mockMvc.perform(post("/api/v1/account")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.customerNumber").value(1))
                .andExpect(jsonPath("$.transactionStatusCode").value(201))
                .andExpect(jsonPath("$.transactionStatusDescription")
                        .value("Customer account created"));

        verify(accountService, times(1))
                .createAccount(any(CreateAccountReq.class));
    }

    @Test
    void createAccount_missingCustomerName_returnsBadRequest() throws Exception{
        String requestJson = "{"
                + "\"customerMobile\":\"09171234567\","
                + "\"customerEmail\":\"test@example.com\","
                + "\"address1\":\"Test Address\","
                + "\"address2\":\"Unit 1\","
                + "\"accountType\":\"S\""
                + "}";

        mockMvc.perform(post("/api/v1/account")
                .contentType(MediaType.APPLICATION_JSON)
                .content(requestJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.transactionStatusCode").value(400))
                .andExpect(jsonPath("$.transactionStatusDescription")
                        .value("customerName is required field"));

        verify(accountService, never())
                .createAccount(any(CreateAccountReq.class));
    }

    @Test
    void createAccount_missingCustomerMobile_returnsBadRequest() throws Exception{
        String requestJson = "{"
                + "\"customerName\":\"Test Customer\","
                + "\"customerEmail\":\"test@example.com\","
                + "\"address1\":\"Test Address\","
                + "\"address2\":\"Unit 1\","
                + "\"accountType\":\"S\""
                + "}";

        mockMvc.perform(post("/api/v1/account")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.transactionStatusCode").value(400))
                .andExpect(jsonPath("$.transactionStatusDescription")
                        .value("customerMobile is required field"));

        verify(accountService, never())
                .createAccount(any(CreateAccountReq.class));
    }

    @Test
    void createAccount_missingCustomerEmail_returnsBadRequest() throws Exception{
        String requestJson = "{"
                + "\"customerName\":\"Test Customer\","
                + "\"customerMobile\":\"09171234567\","
                + "\"address1\":\"Test Address\","
                + "\"address2\":\"Unit 1\","
                + "\"accountType\":\"S\""
                + "}";

        mockMvc.perform(post("/api/v1/account")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.transactionStatusCode").value(400))
                .andExpect(jsonPath("$.transactionStatusDescription")
                        .value("customerEmail is required field"));

        verify(accountService, never())
                .createAccount(any(CreateAccountReq.class));
    }

    @Test
    void createAccount_missingAddress1_returnsBadRequest() throws Exception{
        String requestJson = "{"
                + "\"customerName\":\"Test Customer\","
                + "\"customerMobile\":\"09171234567\","
                + "\"customerEmail\":\"test@example.com\","
                + "\"address2\":\"Unit 1\","
                + "\"accountType\":\"S\""
                + "}";

        mockMvc.perform(post("/api/v1/account")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.transactionStatusCode").value(400))
                .andExpect(jsonPath("$.transactionStatusDescription")
                        .value("address1 is required field"));

        verify(accountService, never())
                .createAccount(any(CreateAccountReq.class));
    }

    @Test
    void createAccount_missingAccountType_returnsBadRequest() throws Exception{
        String requestJson = "{"
                + "\"customerName\":\"Test Customer\","
                + "\"customerMobile\":\"09171234567\","
                + "\"customerEmail\":\"test@example.com\","
                + "\"address1\":\"Test Address\","
                + "\"address2\":\"Unit 1\""
                + "}";

        mockMvc.perform(post("/api/v1/account")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.transactionStatusCode").value(400))
                .andExpect(jsonPath("$.transactionStatusDescription")
                        .value("accountType(S/C) is required field"));

        verify(accountService, never())
                .createAccount(any(CreateAccountReq.class));
    }

    @Test
    void createAccount_invalidEmail_returnsBadRequest() throws Exception{
        String requestJson = "{"
                + "\"customerName\":\"Test Customer\","
                + "\"customerMobile\":\"09171234567\","
                + "\"customerEmail\":\"invalid-email\","
                + "\"address1\":\"Test Address\","
                + "\"address2\":\"Unit 1\","
                + "\"accountType\":\"S\""
                + "}";

        mockMvc.perform(post("/api/v1/account")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.transactionStatusCode").value(400))
                .andExpect(jsonPath("$.transactionStatusDescription")
                        .value("Invalid email format"));

        verify(accountService, never())
                .createAccount(any(CreateAccountReq.class));
    }

    @Test
    void createAccount_invalidAccountType_returnsBadRequest() throws Exception{
        String requestJson = "{"
                + "\"customerName\":\"Test Customer\","
                + "\"customerMobile\":\"09171234567\","
                + "\"customerEmail\":\"test@example.com\","
                + "\"address1\":\"Test Address\","
                + "\"address2\":\"Unit 1\","
                + "\"accountType\":\"X\""
                + "}";

        mockMvc.perform(post("/api/v1/account")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.transactionStatusCode").value(400))
                .andExpect(jsonPath("$.transactionStatusDescription")
                        .value("Invalid request"));

        verify(accountService, never())
                .createAccount(any(CreateAccountReq.class));
    }

    @Test
    void getAccountDetails_existingCustomer_returnsFound() throws Exception {
        AccountDetailsResp account = new AccountDetailsResp(
                1L,
                "Savings",
                new BigDecimal("500.00")
        );

        CustomerInquiryResp response = CustomerInquiryResp.builder()
                .customerNumber(1L)
                .customerName("Test Customer")
                .customerMobile("09171234567")
                .customerEmail("test@example.com")
                .address1("Test Address")
                .address2("Unit 1")
                .savings(Collections.singletonList(account))
                .transactionStatusCode(302)
                .transactionStatusDescription("Customer Account found")
                .build();

        when(accountService.getAccountDetails(1L))
                .thenReturn(response);

        mockMvc.perform(get("/api/v1/account/1"))
                .andExpect(status().isFound())
                .andExpect(jsonPath("$.customerNumber").value(1L))
                .andExpect(jsonPath("$.customerName").value("Test Customer"))
                .andExpect(jsonPath("$.customerMobile").value("09171234567"))
                .andExpect(jsonPath("$.customerEmail").value("test@example.com"))
                .andExpect(jsonPath("$.address1").value("Test Address"))
                .andExpect(jsonPath("$.savings").isArray())
                .andExpect(jsonPath("$.savings.length()").value(1))
                .andExpect(jsonPath("$.savings[0].accountNumber").value(1L))
                .andExpect(jsonPath("$.savings[0].accountType").value("Savings"))
                .andExpect(jsonPath("$.savings[0].availableBalance").value(500.00))
                .andExpect(jsonPath("$.transactionStatusCode").value(302))
                .andExpect(jsonPath("$.transactionStatusDescription")
                        .value("Customer Account found"));

        verify(accountService, times(1)).getAccountDetails(1L);
    }

    @Test
    void getAccountDetails_notExistingCustomer_returnsNotFound() throws Exception {
        when(accountService.getAccountDetails(100L))
                .thenThrow(new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Customer not found"
                ));

        mockMvc.perform(get("/api/v1/account/100"))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.transactionStatusCode").value(401))
                .andExpect(jsonPath("$.transactionStatusDescription")
                        .value("Customer not found"));

        verify(accountService, times(1)).getAccountDetails(100L);
    }
}