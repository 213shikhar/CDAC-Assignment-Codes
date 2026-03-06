package com.cdac.SpringCore.FactoryMethodDi;

public class Exam {
	String date;
	String subject;
	String time;
	public Exam(String date, String subject, String time) {
		super();
		this.date = date;
		this.subject = subject;
		this.time = time;
	}
	public Exam() {
		super();
	}
	@Override
	public String toString() {
		return "Exam [date=" + date + ", subject=" + subject + ", time=" + time + "]";
	}
	
}
