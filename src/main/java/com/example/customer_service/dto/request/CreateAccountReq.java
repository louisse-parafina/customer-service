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

    @NotBlank
    @Size(max = 50)
    private String customerName;

    @NotBlank
    @Size(max = 20)
    private String customerMobile;

    @NotBlank(message = "Email is required field")
    @Size(max = 50)
    @Email(message = "Invalid email format")
    private String customerEmail;

    @NotBlank
    @Size(max = 100)
    private String address;

    @Size(max = 100)
    private String address2;

    @NotNull
    private AccountType accountType; // included based on request detail
}
