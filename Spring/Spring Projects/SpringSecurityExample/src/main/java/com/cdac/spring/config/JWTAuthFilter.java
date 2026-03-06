package com.cdac.spring.config;

import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import com.cdac.spring.service.CustomUserDetailService;
import com.cdac.spring.util.JWTUtility;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class JWTAuthFilter extends OncePerRequestFilter{

	@Autowired
	JWTUtility jwtUtility;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		// TODO 1. extract, 2. decode, 3. validate, 4. check_expiry
		
				// extract token
				String token=null;
				String username=null;
				String authheader=request.getHeader("Authorization");
				if(authheader!=null&&authheader.startsWith("Bearer ")) {
					token=authheader.substring(7);
					username=jwtUtility.extractUsername(token);
					
					// decode token
					if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null) {
					
						UserDetails userDetails	= new CustomUserDetailService().loadUserByUsername(username);
						
						// validate token
						if(jwtUtility.validateToken(token)) {
							UsernamePasswordAuthenticationToken authToken = 
									new UsernamePasswordAuthenticationToken(userDetails, userDetails.getAuthorities());
							authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
							SecurityContextHolder.getContext().setAuthentication(authToken);
						}
					
						filterChain.doFilter(request, response);
					}
					
					//check expiry
				}
		}
}
