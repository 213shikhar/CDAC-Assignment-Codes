package com.cdac.spring.model;

import org.springframework.stereotype.Component;

@Component
public class Company {
	
	 String title;
	 long turnover;
		String gstinno;
		String address;
	public String getTitle() {
		return title;
	}

	 public void setTitle(String title) {
		 this.title = title;
	 }

	 public long getTurnover() {
		 return turnover;
	 }

	 public void setTurnover(long turnover) {
		 this.turnover = turnover;
	 }

	 public String getGstinno() {
		 return gstinno;
	 }

	 public void setGstinno(String gstinno) {
		 this.gstinno = gstinno;
	 }

	 public String getAddress() {
		 return address;
	 }

	 public void setAddress(String address) {
		 this.address = address;
	 }

	
	
	@Override
	public String toString() {
		return "Company [title=" + title + ", turnover=" + turnover + ", gstinno=" + gstinno + ", Address=" + address
				+ "]";
	}

	public Company(String title, long turnover, String gstinno, String address) {
		super();
		this.title = title;
		this.turnover = turnover;
		this.gstinno = gstinno;
		this.address = address;
	}

	public Company() {
		super();
	}
	
	

}
