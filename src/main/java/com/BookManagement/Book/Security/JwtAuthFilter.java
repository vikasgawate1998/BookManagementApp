package com.BookManagement.Book.Security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.JwtException;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;

import java.io.IOException;
import java.util.List;

public class JwtAuthFilter extends OncePerRequestFilter {

  private final JwtService jwtService;

  public JwtAuthFilter(JwtService jwtService) {
    this.jwtService = jwtService;
  }

  @Override
  protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain)
      throws ServletException, IOException {
    String auth = req.getHeader("Authorization");
    if (auth != null && auth.startsWith("Bearer ")) {
      String token = auth.substring(7);
      try {
        Jws<Claims> jws = jwtService.parse(token);
//        Claims c = jws.getBody();
//        String username = c.getSubject();/        // roles claim is optional; if present map to authorities
        String username = jws.getBody().getSubject();

//        List<String> roles = c.get("roles", List.class);
//        var authorities = roles == null ? List.<SimpleGrantedAuthority>of()
//            : roles.stream().map(SimpleGrantedAuthority::new).toList();

        var authentication = new UsernamePasswordAuthenticationToken(username, null, List.of());
        SecurityContextHolder.getContext().setAuthentication(authentication);
      } catch (JwtException e) {
        // Invalid or expired token -> clear context, continue; endpoint can respond 401
        //SecurityContextHolder.clearContext();
    	  res.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
      }
    }
    chain.doFilter(req, res);
  }
}
