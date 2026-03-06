package com.cdac.spring.MyProject.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;

import com.cdac.spring.MyProject.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
	public List<Employee> getByName(String name);
	public List<Employee> getByNameEndingWith(String name);
	
	@NativeQuery("Select * from employee")
	public Iterable<Employee> getDetail();
	
	@Query("select e from employee e where e.name =: name and e.department =: department")
	public Iterable<Employee>getByNameAndDepartment(String name, String department);
	
}
