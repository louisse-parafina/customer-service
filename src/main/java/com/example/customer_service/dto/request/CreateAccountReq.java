package com.example.customer_service.dto.request;

import com.example.customer_service.enums.AccountType;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Getter
@Setter
@NoArgsConstructor
public class CreateAccountReq {

    @NotBlank(message = "customerName is required field")
    @Size(max = 50)
    private String customerName;

    @NotBlank(message = "customerMobile is required field")
    @Size(max = 20)
    private String customerMobile;

    @NotBlank(message = "customerEmail is required field")
    @Size(max = 50)
    @Email(message = "Invalid email format")
    private String customerEmail;

    @NotBlank(message = "address1 is required field")
    @Size(max = 100)
    private String address1;

    @Size(max = 100)
    private String address2;

    @NotNull(message = "accountType(S/C) is required field")
    private AccountType accountType; // included based on request detail
}
