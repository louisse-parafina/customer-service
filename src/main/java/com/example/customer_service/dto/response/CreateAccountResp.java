package com.example.customer_service.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateAccountResp {

    private Long customerNumber;

    private Integer transactionStatusCode;

    private String transactionStatusDescription;
}
