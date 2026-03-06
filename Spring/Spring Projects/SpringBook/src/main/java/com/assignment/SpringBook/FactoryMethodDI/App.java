package com.assignment.SpringBook.FactoryMethodDI;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main( String[] args ){
        ApplicationContext context = new ClassPathXmlApplicationContext("com/assignment/SpringBook/FactoryMethodDI/config.xml");
        Book bk1 = (Book) context.getBean("b1");
        System.out.println(bk1);  
    }
}