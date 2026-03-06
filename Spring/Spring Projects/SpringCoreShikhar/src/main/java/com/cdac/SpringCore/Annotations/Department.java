package com.cdac.SpringCore.Annotations;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Department implements InitializingBean, DisposableBean{
	
	@Value("2003")
	int did;
	@Value("CSE")
	String dname;
	@Value("SDE")
	String technology;
	@Override
	public String toString() {
		return "Department [did=" + did + ", dname=" + dname + ", technology=" + technology + "]";
	}
	@Override
	public void destroy() throws Exception {
		// TODO Auto-generated method stub
		System.out.println("Destroy Method");
	}
	@Override
	public void afterPropertiesSet() throws Exception {
		// TODO Auto-generated method stub
		System.out.println("Init Method");
	}
}