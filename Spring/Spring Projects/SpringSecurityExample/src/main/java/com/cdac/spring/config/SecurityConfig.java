package com.cdac.spring.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import com.cdac.spring.service.CustomUserDetailService;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	 	@Bean
//	 	@PreAuthorize("String")
	    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
	        http.csrf(csrf->csrf.disable())
	        .authorizeHttpRequests(auth->auth.
	        		requestMatchers("/register")
	        		.permitAll()
	        		.anyRequest()
	        		.authenticated())
	        
					/*
					 * .authorizeHttpRequests(auth-> auth.requestMatchers("/user/**").
					 * hasRole("USER"))
					 */
	        		
	        		.httpBasic(withDefaults());
	        
	        return http.build();
	    }
			
		  @Bean 
		  public UserDetailsService userDetailsService() { 
			 return new CustomUserDetailService();
		  }
		 
		  @Bean
		  public PasswordEncoder getPasswordEncoder() {
			  return new BCryptPasswordEncoder();
		  }

		  @Bean
		  public AuthenticationManager authenticationManager(UserDetailsService userDetailsService,PasswordEncoder passwordEncoder) {
			  DaoAuthenticationProvider provider=new DaoAuthenticationProvider(userDetailsService);
			  provider.setPasswordEncoder(passwordEncoder);
			  return new ProviderManager(provider);
		  }
}
