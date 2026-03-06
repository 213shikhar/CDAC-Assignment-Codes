package com.cdac.spring;

public class Data {
	int num1;
	int num2;
	
	public int sum(int n1, int n2) {
		num1 = n1;
		num2 = n2;
		return num1+num2;
	}
	
	public int product(int n1, int n2) {
		num1=n1;
		num2=n2;
		return num1*num2;
	}
	
	boolean isGreater(int n1, int n2) {
		num1=n1;
		num2 = n2;
		if(num1>num2) {return true;}
		else {return false;}
	}
	
	private Integer value(Integer n1) {
		num1=n1;
		return num1;
	}

}
