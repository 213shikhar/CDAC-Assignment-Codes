package com.assignment.SpringBook.SetterDI;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main( String[] args ){
        ApplicationContext context = new ClassPathXmlApplicationContext("com/assignment/SpringBook/SetterDI/config.xml");
        Book bk1 = (Book) context.getBean("b1");
        System.out.println(bk1);
        Book Bk2 = (Book) context.getBean("b2");
        System.out.println(Bk2);  
        Book Bk3 = (Book) context.getBean("b3");
        System.out.println(Bk3);  
    }
}
