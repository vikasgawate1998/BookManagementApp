package com.BookManagement.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.*;

import com.BookManagement.Book.Security.JwtService;
import com.BookManagement.BookAuthontication.AuthRequest;
import com.BookManagement.BookAuthontication.AuthResponse;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

  private final AuthenticationManager authenticationManager;
  private final JwtService jwtService;

  public AuthController(AuthenticationManager am, JwtService jwtService) {
    this.authenticationManager = am;
    this.jwtService = jwtService;
  }

  @PostMapping("/logins")
  public Map<String,Object> login(@RequestParam String username) {
    String token = jwtService.generate(username, Map.of("role","USER"));
    return Map.of("accessToken", token, "tokenType", "Bearer");
  }

  @PostMapping("/login")
  public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest req) {
    Authentication auth = authenticationManager.authenticate(
        new UsernamePasswordAuthenticationToken(req.username, req.password));

    String username = auth.getName();
    List<String> roles = auth.getAuthorities().stream()
        .map(GrantedAuthority::getAuthority).toList();

    Map<String, Object> claims = new HashMap<>();
    claims.put("roles", roles);

    String token = jwtService.generate(username, claims);
    return ResponseEntity.ok(new AuthResponse(token));
  }
}
