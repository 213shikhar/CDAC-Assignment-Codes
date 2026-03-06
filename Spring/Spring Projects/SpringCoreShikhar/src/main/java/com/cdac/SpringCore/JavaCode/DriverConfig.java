package com.cdac.SpringCore.JavaCode;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class DriverConfig {
	
	@Bean(name="d1", initMethod="entry", destroyMethod="exit")
	@Primary
	public Driver getDriver() {
		Driver d = new Driver();
		d.setDrivername("JDBC");
		d.setPassword("sdhfkj");
		d.setUrl("sbdhfj");
		d.setUsername("sgd");
		return d;
	}
	
	@Bean(name="d2")
	public Driver getDriver2() {
		Driver d = new Driver();
		d.setDrivername("Oracle");
		d.setPassword("sdhfkj");
		d.setUrl("sbdhfj");
		d.setUsername("sgd");
		return d;
	}
}