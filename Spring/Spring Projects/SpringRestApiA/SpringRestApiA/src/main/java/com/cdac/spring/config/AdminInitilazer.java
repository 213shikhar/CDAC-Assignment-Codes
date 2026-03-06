package com.cdac.spring.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.cdac.spring.dao.UsersRepository;
import com.cdac.spring.model.Users;

@Component
public class AdminInitilazer implements CommandLineRunner{
	@Autowired
	UsersRepository usersRepository;
	
	@Autowired
	PasswordEncoder passwordEncoder;
	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		if(usersRepository.findByUsername("admin").isEmpty())
		{
			Users user=new Users();
			user.setUsername("admin");
			user.setPassword(passwordEncoder.encode("admin@1234"));
			user.setRole("ROLE_ADMIN");
			usersRepository.save(user);
			System.out.println("✅ Admin user created successfully.");
        } else {
            System.out.println("ℹ️ Admin user already exists.");
        }
		
	}

}
