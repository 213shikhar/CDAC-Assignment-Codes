package com.cdac.SpringCore.ConstructorDi;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class CustomerApp {
	public static void main( String[] args ){
        ApplicationContext context = new ClassPathXmlApplicationContext("com/cdac/SpringCore/ConstructorDi/constrConfig.xml");  
        Customer cust1 = (Customer) context.getBean("c1");
        System.out.println(cust1);

        Customer cust2 = (Customer) context.getBean("c2");
        System.out.println(cust2);
        
        Customer cust3 = (Customer) context.getBean("c3");
        System.out.println(cust3);
        
        Customer cust0 = (Customer) context.getBean("c0");
        System.out.println(cust0);
    }
}