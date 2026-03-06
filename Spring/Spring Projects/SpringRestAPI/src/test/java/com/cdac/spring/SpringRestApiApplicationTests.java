package com.cdac.spring;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class SpringRestApiApplicationTests {
	
	Data D = new Data();
	
	@Test
	void contextLoads() {}
	
	@BeforeAll
	public static void All() {
		System.out.println("This will execute once for all settings!");
	}
	
	@BeforeEach
	public void each() {
		System.out.println("This will execute for each case!");
	}
	
	@Test
	public void sumTest() {
		System.out.println("This is sum test case");
		int actualResult = D.sum(10, 20);
		assertEquals(30, actualResult);
	}
	
	@Test
	public void greaterTest() {
		
		boolean actualResult = D.isGreater(50, 48);
		assertTrue(actualResult);
	}
	
	@AfterEach
	public void each1() {System.out.println("After Each Case!");}
	
	@AfterAll
	public static void destroyAll() {System.out.println("After All Cases, Only Once!");}

}
