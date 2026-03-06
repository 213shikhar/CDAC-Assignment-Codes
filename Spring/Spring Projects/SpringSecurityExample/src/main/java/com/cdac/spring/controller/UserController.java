package com.cdac.spring.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {
	
	@GetMapping("/data")
	public String data()
	{
		return "this is user api available for user";
	}
	
	@GetMapping("/admin")
	public String data2()
	{
		return "this is admin api available for user";
	}
}
