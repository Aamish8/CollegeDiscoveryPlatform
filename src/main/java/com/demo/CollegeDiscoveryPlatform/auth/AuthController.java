package com.demo.CollegeDiscoveryPlatform.auth;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.CollegeDiscoveryPlatform.security.LoginRequest;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {
  private final AuthService authService;
  @PostMapping("/signup")
  public AuthResponse signup(@Valid @RequestBody AuthRequest request) {
	  return authService.signUp(request);
  }
  @PostMapping("/login")
  public AuthResponse login(@Valid @RequestBody LoginRequest request) {
	  return authService.login(request);
  }
}
