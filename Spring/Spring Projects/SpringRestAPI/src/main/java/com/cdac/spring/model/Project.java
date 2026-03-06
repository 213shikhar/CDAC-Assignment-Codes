package com.cdac.spring.model;

import org.springframework.stereotype.Component;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
@Component
public class Project {
	@Id
	int id;
	String name;
	String technology;
	String department;
	String manager;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getTechnology() {
		return technology;
	}
	public void setTechnology(String technology) {
		this.technology = technology;
	}
	public String getDepartment() {
		return department;
	}
	public void setDepartment(String department) {
		this.department = department;
	}
	public String getManager() {
		return manager;
	}
	public void setManager(String manager) {
		this.manager = manager;
	}
	public Project(int id, String name, String technology, String department, String manager) {
		super();
		this.id = id;
		this.name = name;
		this.technology = technology;
		this.department = department;
		this.manager = manager;
	}
	public Project() {
		super();
	}
	@Override
	public String toString() {
		return "Project [id=" + id + ", name=" + name + ", technology=" + technology + ", department=" + department
				+ ", manager=" + manager + "]";
	}
	
	

}
