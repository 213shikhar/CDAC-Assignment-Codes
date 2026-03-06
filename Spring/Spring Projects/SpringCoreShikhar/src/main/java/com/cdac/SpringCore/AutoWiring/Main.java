package com.cdac.SpringCore.AutoWiring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
	public static void main( String[] args ){
        ApplicationContext context = new ClassPathXmlApplicationContext("com/cdac/SpringCore/AutoWiring/autoConfig.xml");
        Course c = (Course) context.getBean("c1");
        System.out.println(c);
        
        Course co2 = (Course) context.getBean("c2");
        System.out.println(co2);
        
        Course co3 = (Course) context.getBean("c3");
        System.out.println(co3);
    }
}
