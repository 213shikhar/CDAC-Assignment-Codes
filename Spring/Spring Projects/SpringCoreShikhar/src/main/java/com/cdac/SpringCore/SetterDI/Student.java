package com.cdac.SpringCore.SetterDI;

import java.util.List;
import java.util.Map;
import java.util.Set;

public class Student {
	int rollNo;
	String sname;
	double marks;
	List <String> phoneno;
	Set <String> emails;
	Map <String, Integer> courses;
	Address address; // user defined property
	
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	public int getRollNo() {
		return rollNo;
	}
	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}
	public String getSname() {
		return sname;
	}
	public void setSname(String sname) {
		this.sname = sname;
	}
	public double getMarks() {
		return marks;
	}
	public void setMarks(double marks) {
		this.marks = marks;
	}
	public List<String> getPhoneno() {
		return phoneno;
	}
	public void setPhoneno(List<String> phoneno) {
		this.phoneno = phoneno;
	}
	public Set<String> getEmails() {
		return emails;
	}
	public void setEmails(Set<String> emails) {
		this.emails = emails;
	}
	public Map<String, Integer> getCourses() {
		return courses;
	}
	public void setCourses(Map<String, Integer> courses) {
		this.courses = courses;
	}
	
	public void entry() {
		System.out.println("Entry Method");
	}
	
	public void exit() {
		System.out.println("Exit Method");
	}
	
	@Override
	public String toString() {
		return "Student [rollNo=" + rollNo + ", sname=" + sname + ", marks=" + marks + ", phoneno=" + phoneno
				+ ", emails=" + emails + ", courses=" + courses + ", address=" + address + "]";
	}
}