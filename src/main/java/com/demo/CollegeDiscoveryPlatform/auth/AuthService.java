package com.demo.CollegeDiscoveryPlatform.auth;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.demo.CollegeDiscoveryPlatform.model.User;
import com.demo.CollegeDiscoveryPlatform.repository.UserRepository;
import com.demo.CollegeDiscoveryPlatform.security.JwtService;
import com.demo.CollegeDiscoveryPlatform.security.LoginRequest;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
  private final UserRepository userRepo;
  private final JwtService jwtService;
  private final PasswordEncoder passwordEncoder;
  public AuthResponse signUp(AuthRequest request) {
	  if(userRepo.findByEmail(request.getEmail()).isPresent()) {
		  throw new RuntimeException("User already registered");
	  }
	  User user=new User();
	  user.setName(request.getName());
	  user.setEmail(request.getEmail());
	  user.setPassword(passwordEncoder.encode(request.getPassword()));
	  User saved=userRepo.save(user);
	  return new AuthResponse(jwtService.generateToken(saved.getEmail()));
  }
  public AuthResponse login(LoginRequest request) {
	  User user=userRepo.findByEmail(request.getEmail())
			  .orElseThrow(()->new RuntimeException("Invalid email or password"));
	  if(!passwordEncoder.matches(request.getPassword(),user.getPassword())) {
		  throw new RuntimeException("Invalid email or password");
	  }
	  return new AuthResponse(jwtService.generateToken(user.getEmail()));
  }
}
