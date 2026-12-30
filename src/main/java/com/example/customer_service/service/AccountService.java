package com.example.customer_service.service;

import com.example.customer_service.dto.request.CreateAccountReq;
import com.example.customer_service.dto.response.CreateAccountResp;
import com.example.customer_service.dto.response.CustomerInquiryResp;

public interface AccountService {

    CreateAccountResp createAccount(CreateAccountReq req);

    CustomerInquiryResp getAccountDetails(Long customerNumber);
}
