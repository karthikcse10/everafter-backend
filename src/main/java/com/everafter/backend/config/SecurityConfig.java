package com.everafter.backend.config;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.*;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfigurationSource;

@Configuration
public class SecurityConfig {
  @Bean public PasswordEncoder encoder() { return new BCryptPasswordEncoder(); }

  // No JWT, cookies or tokens: every endpoint is open. Local/demo use only.
  @Bean public SecurityFilterChain chain(
      HttpSecurity http,
      @Qualifier("corsConfigurationSource") CorsConfigurationSource cors) throws Exception {
    return http.csrf(c -> c.disable()).cors(c -> c.configurationSource(cors))
        .authorizeHttpRequests(a -> a.anyRequest().permitAll()).build();
  }
}