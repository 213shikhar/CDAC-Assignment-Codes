package com.springaop.SpringAOP.annotation;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Account {
	@Value("5000")
	double balance;
	@Value("323454")
	int acctno;
	@Value("mahesh")
	String name;
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public int getAcctno() {
		return acctno;
	}
	public void setAcctno(int acctno) {
		this.acctno = acctno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	@Override
	public String toString() {
		return "Account [balance=" + balance + ", acctno=" + acctno + ", name=" + name + "]";
	}
	
	public void deposit()
	{
		System.out.println("deposit called");
		balance=balance+2000;
	}

	public void withdraw()
	{
		System.out.println("withdraw called");
		balance=balance-2000;
	}
}