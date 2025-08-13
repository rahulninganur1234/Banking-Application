package com.example.banking_app.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.example.banking_app.entity.AccountHolder;

public interface AccountRepository extends JpaRepository<AccountHolder, Long> {
    AccountHolder findByAccountNumber(String accountNumber);
}

