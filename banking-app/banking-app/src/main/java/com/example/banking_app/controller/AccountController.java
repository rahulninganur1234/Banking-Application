package com.example.banking_app.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.banking_app.dto.DepositRequest;
import com.example.banking_app.dto.TransferRequest;
import com.example.banking_app.dto.WithdrawRequest;
import com.example.banking_app.entity.AccountHolder;
import com.example.banking_app.service.AccountService;


@RestController
@RequestMapping("/accounts")
public class AccountController {

    private final AccountService accountService;
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    @PostMapping
    public AccountHolder create(@RequestBody AccountHolder accountHolder) {
        return accountService.createAccount(accountHolder);
    }

    @GetMapping
    public List<AccountHolder> getAll() {
        return accountService.getAllAccounts();
    }

    @GetMapping("/{id}")
    public AccountHolder getById(@PathVariable Long id) {
        return accountService.getAccountById(id);
    }

    @PostMapping("/deposit")
    public String deposit(@RequestBody DepositRequest request) {
        accountService.deposit(request);
        return "Amount deposited successfully!";
    }

    @PostMapping("/withdraw")
    public String withdraw(@RequestBody WithdrawRequest request) {
        accountService.withdraw(request);
        return "Amount withdrawn successfully!";
    }

    @PostMapping("/transfer")
    public String transfer(@RequestBody TransferRequest request) {
        accountService.transfer(request);
        return "Amount transferred successfully!";
    }
}
