package com.cdac.SpringCore.FactoryMethodDi;

public class University {
	// factory method
	public static Exam getExam() {
		return new Exam("12-12-2025", "data structure", "4pm");
	}
}
