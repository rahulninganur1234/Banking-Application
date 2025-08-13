package com.example.banking_app.service;


import java.util.List;

import com.example.banking_app.dto.DepositRequest;
import com.example.banking_app.dto.TransferRequest;
import com.example.banking_app.dto.WithdrawRequest;
import com.example.banking_app.entity.AccountHolder;

public interface AccountService {
    AccountHolder createAccount(AccountHolder accountHolder);
    List<AccountHolder> getAllAccounts();
    AccountHolder getAccountById(Long id);
    void deposit(DepositRequest request);
    void withdraw(WithdrawRequest request);
    void transfer(TransferRequest request);
}