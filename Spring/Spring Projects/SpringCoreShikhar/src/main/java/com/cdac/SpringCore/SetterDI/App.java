package com.cdac.SpringCore.SetterDI;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main( String[] args ){
        AbstractApplicationContext context = new ClassPathXmlApplicationContext("com/cdac/SpringCore/SetterDI/config.xml");
    	
        
        Student stu1 = (Student) context.getBean("s1");
        System.out.println(stu1);
        
        context.registerShutdownHook();
    }
}