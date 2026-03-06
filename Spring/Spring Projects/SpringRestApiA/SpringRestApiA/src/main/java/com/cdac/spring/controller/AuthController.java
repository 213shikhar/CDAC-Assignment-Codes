package com.cdac.spring.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.cdac.spring.model.AuthUser;
import com.cdac.spring.util.JWTUtility;

@RestController
public class AuthController {
	@Autowired
	AuthenticationManager authenticationManager;
	@Autowired
	JWTUtility jwtUtility;
	
	@PostMapping("/register")
	public String generateToken(@RequestBody AuthUser authUser)
	{
		authenticationManager.authenticate(new 
				UsernamePasswordAuthenticationToken(authUser.getUsername(), authUser.getPassword()));
		return jwtUtility.generateToken(authUser.getUsername());
		
	}
}
