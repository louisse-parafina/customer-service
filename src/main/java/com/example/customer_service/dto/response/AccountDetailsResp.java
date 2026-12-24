package com.example.customer_service.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountDetailsResp {

    private Long accountNumber;

    private String accountType;

    private BigDecimal availableBalance;

}
