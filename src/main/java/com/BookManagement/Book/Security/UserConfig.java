package com.BookManagement.Book.Security;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class UserConfig {

  @Bean
  public UserDetailsService userDetailsService(PasswordEncoder encoder) {
    // user:pass, admin:pass (BCrypt)
    var user = User.withUsername("Vikas")
        .password(encoder.encode("Vikas@1998"))
        .roles("USER")
        .build();
    var admin = User.withUsername("admin")
        .password(encoder.encode("pass"))
        .roles("ADMIN")
        .build();
    return new InMemoryUserDetailsManager(user, admin);
  }

  @Bean
  public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
  }
}
