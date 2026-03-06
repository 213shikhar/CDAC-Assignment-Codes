package com.cdac.spring.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.cdac.spring.Data;
import com.cdac.spring.dao.ProjectRepository;
import com.cdac.spring.model.Project;

@ExtendWith(MockitoExtension.class)
public class ProjectServiceImpleTest {
	
	@Mock
	Data data;
	@Mock
	ProjectRepository projectRepository;
	
	@Test
	public void saveProjectTest()
	{
		Project p=new Project();
		p.setDepartment("Training");
		p.setId(101);
		p.setManager("Mr. Hemant");
		p.setName("Corporate Training");
		p.setTechnology("Android");
		
		Mockito.when(projectRepository.save(p)).thenReturn(p);
		
		Project proj=projectRepository.save(p);
		assertEquals(p, proj);
	}

	@Test
	public void delProjectTest()
	{
		Project p=new Project();
		p.setDepartment("Training");
		p.setId(101);
		p.setManager("Mr. Hemant");
		p.setName("Corporate Training");
		p.setTechnology("Android");
		projectRepository.save(p);
		
		doNothing().when(projectRepository).deleteById(101);
		
		projectRepository.deleteById(101);
		verify(projectRepository,times(1)).deleteById(101);
		
	}
	@Test
	public void privatemethodTest() throws NoSuchMethodException, IllegalAccessException, InvocationTargetException
	{
		Method me=data.getClass().getDeclaredMethod("value", Integer.class);
		me.setAccessible(true);
		Integer result=(int) me.invoke(data, 10);
		
		assertEquals(10, result);
	}
}
