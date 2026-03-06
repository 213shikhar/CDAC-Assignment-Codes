package com.cdac.SpringCore.AutoWiring;

public class Course {
	String cName;
	String tech;
	Faculty faculty;
	public String getcName() {
		return cName;
	}
	public void setcName(String cName) {
		this.cName = cName;
	}
	public String getTech() {
		return tech;
	}
	public void setTech(String tech) {
		this.tech = tech;
	}
	public Faculty getFaculty() {
		return faculty;
	}
	public void setFaculty(Faculty faculty) {
		this.faculty = faculty;
	}
	@Override
	public String toString() {
		return "Course [cName=" + cName + ", tech=" + tech + ", faculty=" + faculty + "]";
	}
	public Course(String cName, String tech) {
		super();
		this.cName = cName;
		this.tech = tech;
	}
	public Course(Faculty faculty) {
		super();
		this.faculty=faculty;
	}
	
	public Course() {
		super();
	}
		
}
