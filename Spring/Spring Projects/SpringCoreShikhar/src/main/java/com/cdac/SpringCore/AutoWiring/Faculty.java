package com.cdac.SpringCore.AutoWiring;

public class Faculty {
	String fName;
	String expertise;

	public Faculty(String fName, String expertise) {
		super();
		this.fName = fName;
		this.expertise = expertise;
	}
	public String getfName() {
		return fName;
	}
	public void setfName(String fName) {
		this.fName = fName;
	}
	public String getExpertise() {
		return expertise;
	}
	public void setExpertise(String expertise) {
		this.expertise = expertise;
	}
	public Faculty() {
		super();
	}


	@Override
	public String toString() {
		return "Faculty [fName=" + fName + ", expertise=" + expertise + "]";
	}
}
