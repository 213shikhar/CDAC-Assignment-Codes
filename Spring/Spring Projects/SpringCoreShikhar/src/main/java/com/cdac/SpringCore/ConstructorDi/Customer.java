package com.cdac.SpringCore.ConstructorDi;
import java.util.List;

public class Customer {
	int custId;
	String cName;
	String cAddress;
	List<String> emails;

	public Customer(int custId, String cName, String cAddress) {
		super();
		this.custId = custId;
		this.cName = cName;
		this.cAddress = cAddress;
	}

	public Customer(int custId, String cName, String cAddress, List<String> emails) {
		super();
		this.custId = custId;
		this.cName = cName;
		this.cAddress = cAddress;
		this.emails = emails;
	}

	@Override
	public String toString() {
		return "Customer [custId=" + custId + ", cName=" + cName + ", cAddress=" + cAddress + "]";
	}
}