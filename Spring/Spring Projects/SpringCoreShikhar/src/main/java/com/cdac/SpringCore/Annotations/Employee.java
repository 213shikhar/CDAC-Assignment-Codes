package com.cdac.SpringCore.Annotations;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Employee {
	@Value("213")
	int eid;
	
	@Value("Shikhar")
	String ename;
	
	@Value("700000")
	double esal;

	//@Autowired
	Department department;
	
	@Autowired
	public Employee(Department department) {
		super();
		this.department = department;
	}
	
	public Department getDepartment() {
		return department;
	}
	//@Autowired
	public void setDepartment(Department department) {
		this.department = department;
	}
	public Employee() {
		super();
	}
	public Employee(int eid, String ename, double esal) {
		super();
		this.eid = eid;
		this.ename = ename;
		this.esal = esal;
	}
	public int getEid() {
		return eid;
	}
	public void setEid(int eid) {
		this.eid = eid;
	}
	public String getEname() {
		return ename;
	}
	public void setEname(String ename) {
		this.ename = ename;
	}
	public double getEsal() {
		return esal;
	}
	public void setEsal(double esal) {
		this.esal = esal;
	}
	
	@PostConstruct
	public void entry() {
		System.out.println("Entry Method");
	}
	
	@PreDestroy
	public void exit() {
		System.out.println("Exit Method");
	}
	
	@Override
	public String toString() {
		return "Employee [eid=" + eid + ", ename=" + ename + ", esal=" + esal + ", department=" + department + "]";
	}
}