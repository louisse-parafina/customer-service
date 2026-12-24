package com.example.customer_service.repository;

import com.example.customer_service.entity.CustomerAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CustomerAccountRepository extends JpaRepository<CustomerAccount, Long> {

    List<CustomerAccount> findByCustomer_CustomerNumber(Long customerNumber);
}
