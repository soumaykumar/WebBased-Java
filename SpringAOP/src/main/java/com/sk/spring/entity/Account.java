package com.sk.spring.entity;

import org.springframework.stereotype.Component;

@Component
public class Account {
	
	String name ="CDAC";
	String branch="NOIDA";
	double balance=10000;
	long accountno=56787L;
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public long getAccountno() {
		return accountno;
	}
	public void setAccountno(long accountno) {
		this.accountno = accountno;
	}
	@Override
	public String toString() {
		return "Account [name=" + name + ", branch=" + branch + ", balance=" + balance + ", accountno=" + accountno
				+ "]";
	}
	public void deposit() {
		balance= balance+2000;
	}
	public void withdraw( ) {
		balance= balance-1000;
	}
	public void checkBalance() {
		System.out.println("Acccount balance is "+balance);
	}
}
