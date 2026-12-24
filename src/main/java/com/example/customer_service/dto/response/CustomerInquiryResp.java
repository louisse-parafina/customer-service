package com.example.customer_service.dto.response;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CustomerInquiryResp {

    private Long customerNumber;

    private String customerName;

    private String customerMobile;

    private String customerEmail;

    private String address1;

    private String address2;

    private List<AccountDetailsResp> savings;

    private Integer transactionStatusCode;

    private String transactionStatusDescription;
}
