package com.cdac.spring.MyProject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import com.cdac.spring.MyProject.dao.EmployeeRepository;
import com.cdac.spring.MyProject.model.Employee;
import java.util.List;
import java.util.Optional;
import org.hibernate.dialect.MySQLDialect;

@SpringBootApplication
public class MyProjectApplication {
	public static void main(String[] args) {
	
		ApplicationContext context = SpringApplication.run(MyProjectApplication.class, args);
		EmployeeRepository repo = context.getBean(EmployeeRepository.class);
		
		// CREATE
//		single person
		Employee e1 = new Employee(213, "Shikhar", "Data Science");
//		repo.save(e1);
		
		// multiple person
		Employee e2 = new Employee(214, "Devika", "AI");
		Employee e3 = new Employee(211, "Jai", "Sholay");
		Employee e4 = new Employee(219, "Veeru", "Sholay");
		List<Employee> empList = List.of(e2,e3,e4); 
//		repo.saveAll(empList);
		
//		Employee returnedObject = repo.save(e); 
//		System.out.println(returnedObject);

//		--------------------------------------------------------
		
//		// READ
//		List<Employee> empList2 = repo.findAll();
//		for(Employee empDisplay : empList2) { 
//			System.out.println(empDisplay); 
//			} 
		
		// to display single data from table 
		Optional<Employee> optEmp = repo.findById(21); // gets object of Optional class Employee e2 = optEmp.get();
		System.out.println(optEmp);

////		--------------------------------------------------------
//		
//		// UPDATE
//		// to update, firstly we will fetch the data that is to be updated 
//		Optional<Employee> optEmp2 = repo.findById(13); // gets object of Optional class 
//		Employee e0 = optEmp.get();
//		System.out.println(e0);	
//		e0.setDepartment("DAI");
//		e0 = repo.save(e0);
//		System.out.println(e0);
		
//		--------------------------------------------------------		

//		// DELETE
//		repo.deleteById(219);
		
		// custom query, will go to emp repo interface
		List<Employee> empList2 = repo.getByName("Shikhar");
		List<Employee> empList3 = repo.getByNameEndingWith("ita");
		Iterable<Employee> list4 = repo.getDetail();
		for(Employee em : list4) {
			System.out.println(em);
		}
		
		Iterable<Employee> list5 = repo.getByNameAndDepartment("Shikhar", "DAI");
		for(Employee em : list5) {
			System.out.println(em);
		}
	}
}