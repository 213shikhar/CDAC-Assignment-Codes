package com.assignment.SpringBook.AutoWiring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main( String[] args ){
        ApplicationContext context = new ClassPathXmlApplicationContext("com/assignment/SpringBook/AutoWiring/config.xml");
        Book bk1 = (Book) context.getBean("b1");
        System.out.println(bk1);
        
        Book Bk2 = (Book) context.getBean("b2");
        System.out.println(Bk2);    
    }
}