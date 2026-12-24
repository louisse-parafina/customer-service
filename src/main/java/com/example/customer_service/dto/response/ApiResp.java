package com.example.customer_service.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiResp {

    private Integer transactionStatusCode;

    private String transactionStatusDescription;
}