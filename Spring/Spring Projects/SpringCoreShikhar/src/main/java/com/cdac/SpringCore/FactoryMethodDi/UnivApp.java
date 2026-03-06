package com.cdac.SpringCore.FactoryMethodDi;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class UnivApp {
	public static void main( String[] args ){
        ApplicationContext context = new ClassPathXmlApplicationContext("com/cdac/SpringCore/FactoryMethodDi/examConfig.xml");
        Exam e = (Exam) context.getBean("uni1");
        System.out.println(e);
        
        Exam e2 = (Exam) context.getBean("uni1");
        System.out.println(e);
    }

}
