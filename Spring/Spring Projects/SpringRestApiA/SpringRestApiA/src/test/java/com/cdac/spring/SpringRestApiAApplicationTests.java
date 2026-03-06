package com.cdac.spring;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.intThat;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringRestApiAApplicationTests {

	Data D=new Data();
	@Test
	void contextLoads() {
	}

	@BeforeAll
	public static  void All()
	{
	System.out.println("this will exceute once for all to do settings");
	}
	
	@BeforeEach
	public void each()
	{
		System.out.println("this should be before each case");
	}
	@Test
	public void sumTest()
	{
		System.out.println("this is addition test");
		int actualresult=D.sum(10,20);
		assertEquals(30,actualresult);
	}
	@Test
	public void greaterTest()
	{
		System.out.println("this is greatest test");
		boolean actual=D.isGreater(20,30);
		assertTrue(actual);
	}
	
	@AfterEach
	public void each1()
	{
		System.out.println("this should be after each case");
	}
	@AfterAll
	public static void destroyAll()
	{
	System.out.println("this will exceute once for all to destroy settings");
	}
}





