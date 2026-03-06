package com.cdac.SpringCore.Annotations;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;

public class EmpApp {
	public static void main(String[] args) {
		AbstractApplicationContext context = new AnnotationConfigApplicationContext(EmpConfig.class);
		Employee e = context.getBean(Employee.class);
		System.out.println(e);
		
		context.registerShutdownHook();
	}
}