package com.springaop.SpringAOP.annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main( String[] args ) {
       ApplicationContext context=new ClassPathXmlApplicationContext("com/springaop/SpringAOP/config.xml");
       
       Account a=context.getBean(Account.class);
       a.setName("Gita");
       System.out.println(a);
       a.deposit();
       a.withdraw();
    }
}