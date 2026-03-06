package com.cdac.SpringCore.JavaCode;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;

public class App {
	public static void main(String[] args) {
		AbstractApplicationContext context = new AnnotationConfigApplicationContext(DriverConfig.class);
		Driver do1 = (Driver) context.getBean("d1");
		System.out.println(do1);
		
		Driver do2 = (Driver) context.getBean("d2");
		System.out.println(do2);
		
		context.registerShutdownHook();
	}
}