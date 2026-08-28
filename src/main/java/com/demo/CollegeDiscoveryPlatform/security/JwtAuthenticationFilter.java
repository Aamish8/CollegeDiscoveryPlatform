package com.demo.CollegeDiscoveryPlatform.security;

import java.io.IOException;
import java.util.Collections;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.demo.CollegeDiscoveryPlatform.model.User;
import com.demo.CollegeDiscoveryPlatform.repository.UserRepository;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class JwtAuthenticationFilter extends OncePerRequestFilter{
	private final JwtService jwtService;
	private final UserRepository userRepo;
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		String authHeader=request.getHeader("Authorization");
		if(authHeader==null||!authHeader.startsWith("Bearer ")) {
			filterChain.doFilter(request,response);
			return;
		}
		String token=authHeader.substring(7);
		String email=jwtService.extractEmail(token);
		User user=userRepo.findByEmail(email).orElse(null);
		if(user!=null) {
			UsernamePasswordAuthenticationToken authentication=new 
			UsernamePasswordAuthenticationToken(user.getEmail(),null,Collections.emptyList());
			if(SecurityContextHolder.getContext().getAuthentication()==null) {
				SecurityContextHolder.getContext().setAuthentication(authentication);
			}
		}
		filterChain.doFilter(request, response);
		
	}

}
