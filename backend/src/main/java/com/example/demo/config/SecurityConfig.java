package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.List;

@Configuration
public class SecurityConfig {

  @Bean
  SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
    http
      .cors(Customizer.withDefaults())
      .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth
        // 0. Contrôle de connexion : admin seulement
        .requestMatchers("/api/auth/**").hasRole("ADMIN")
        // 1. Tout le monde peut LIRE
        .requestMatchers(HttpMethod.GET, "/**").permitAll()
        // 2. Ajouter, modifier, supprimer des annonces : admin seulement
        .requestMatchers("/api/announcements/**").hasRole("ADMIN")
        // 3. Le reste (ex. requête préalable OPTIONS du navigateur)
        .anyRequest().permitAll())
      .httpBasic(Customizer.withDefaults());
    return http.build();
  }

  @Bean
  CorsConfigurationSource corsConfigurationSource() {
    CorsConfiguration config = new CorsConfiguration();
    config.setAllowedOrigins(List.of("http://127.0.0.1:5500", "http://localhost:5500"));
    config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
    config.setAllowedHeaders(List.of("Content-Type", "Authorization"));

    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
    source.registerCorsConfiguration("/api/**", config);
    return source;
  }

  @Bean
  PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }

  @Bean
  UserDetailsService users(PasswordEncoder encoder,
                           @Value("${admin.username}") String user,
                           @Value("${admin.password}") String pass) {
    UserDetails admin = User.withUsername(user)
        .password(encoder.encode(pass))
        .roles("ADMIN")
        .build();
    return new InMemoryUserDetailsManager(admin);
  }
}