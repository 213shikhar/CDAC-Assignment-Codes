package com.cdac.spring.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import com.cdac.spring.Data;
import com.cdac.spring.dao.ProjectRepository;
import com.cdac.spring.model.Project;

@ExtendWith(MockitoExtension.class)
public class ProjectServiceImplementTest {
	
	@Mock
	Data data;
	// we need project repository object
	@Mock
	ProjectRepository projectrepository;
	
	// Testing behavior of saving a Project object without actually hitting the database
	@Test
	public void saveProjectTest() {
		Project p = new Project();
		p.setDepartment("Training");
		p.setId(1975);
		p.setManager("Mr. Ramlal");
		p.setName("Corporate Farming");
		p.setTechnology("Handling Buffalo");
		
		// This Mockito Stubbing -> it tells, When projectrepository.save(p) is called with this exact object p, return p.
		Mockito.when(projectrepository.save(p)).thenReturn(p);
		
		// this is invoking the mocked save method
		Project proj = projectrepository.save(p);
		
		// compare
		assertEquals(p, proj);
	}
	
	@Test
	public void delProjectTest() {
		Project p = new Project();
		p.setDepartment("Training");
		p.setId(1973);
		p.setManager("Mr. Ramlal");
		p.setName("Corporate Gardening");
		p.setTechnology("Handling Buffalo");
		projectrepository.save(p);
		
		// ask ma'am
		doNothing().when(projectrepository).deleteById(1973);
		projectrepository.deleteById(1973);
		verify(projectrepository, times(1)).deleteById(1973); // at least one time call
	}
	
	// testing a private method
	@Test
	public void privatemethodTest() throws NoSuchMethodException, IllegalAccessException, InvocationTargetException {
		Method me = data.getClass().getDeclaredMethod("value", Integer.class);
		me.setAccessible(true);
		Integer result =  (int) me.invoke(data, 10);
		assertEquals(10, result);
		
	}
}
