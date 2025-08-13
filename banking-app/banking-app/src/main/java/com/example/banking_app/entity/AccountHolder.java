package com.example.banking_app.entity;

import jakarta.persistence.*;


@Entity

public class AccountHolder {
    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)  becuas getting error
    private Long id;

    private String name;
    private String email;
    private String phone;

    @Column(unique = true)
    private String accountNumber;
    private double balance;
    
    

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}
    
    
}

