package com.example.banking_app.service;




import org.springframework.stereotype.Service;

import com.example.banking_app.dto.DepositRequest;
import com.example.banking_app.dto.TransferRequest;
import com.example.banking_app.dto.WithdrawRequest;
import com.example.banking_app.entity.AccountHolder;
import com.example.banking_app.exception.ResourceNotFoundException;
import com.example.banking_app.repository.AccountRepository;

import java.util.List;
import java.util.Random;

@Service
public class AccountServiceImp implements AccountService {

    private final AccountRepository accountRepository;

    public AccountServiceImp(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    private String generateAccountNumber() {
        return "WF" + (100000 + new Random().nextInt(900000));
    }

    @Override
    public AccountHolder createAccount(AccountHolder accountHolder) {
        accountHolder.setAccountNumber(generateAccountNumber());
        accountHolder.setBalance(0.0);
        return accountRepository.save(accountHolder);
    }

    @Override
    public List<AccountHolder> getAllAccounts() {
        return accountRepository.findAll();
    }

    @Override
    public AccountHolder getAccountById(Long id) {
        return accountRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Account not found"));
    }

    @Override
    public void deposit(DepositRequest request) {
        AccountHolder acc = accountRepository.findByAccountNumber(request.getAccountNumber());
        acc.setBalance(acc.getBalance() + request.getAmount());
        accountRepository.save(acc);
    }

    @Override
    public void withdraw(WithdrawRequest request) {
        AccountHolder acc = accountRepository.findByAccountNumber(request.getAccountNumber());
        if (acc.getBalance() < request.getAmount()) {
            throw new RuntimeException("Insufficient balance");
        }
        acc.setBalance(acc.getBalance() - request.getAmount());
        accountRepository.save(acc);
    }

    @Override
    public void transfer(TransferRequest request) {
        AccountHolder from = accountRepository.findByAccountNumber(request.getFromAccount());
        AccountHolder to = accountRepository.findByAccountNumber(request.getToAccount());

        if (from.getBalance() < request.getAmount()) {
            throw new RuntimeException("Insufficient balance for transfer");
        }

        from.setBalance(from.getBalance() - request.getAmount());
        to.setBalance(to.getBalance() + request.getAmount());

        accountRepository.save(from);
        accountRepository.save(to);
    }
}

