package com.springaop.SpringAOP.annotation;

public class BankAspect {
	
	public void before()
	{
		System.out.println("Are you trying to do something");
	}

	public void done()
	{
		System.out.println("hurray your task is done successfully");
	}
}
