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

@Configuration 

public class SecurityConfig {

  
  
  @Bean
  SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
    http 
      .csrf(csrf->csrf.disable())
      .authorizeHttpRequests(auth->auth
        .requestMatchers(HttpMethod.GET,"/**").permitAll()
        .requestMatchers("/api/annoucements/**").hasRole("ADMIN")
        .anyRequest().permitAll())
      .httpBasic(Customizer.withDefaults());
      return http.build();
      
  } 
  @Bean 
  PasswordEncoder passwordEncoder() { return new BCryptPasswordEncoder(); }

  @Bean 
  UserDetailsService users(PasswordEncoder encoder,
                           @Value("${admin.username}") String user,
                           @Value("${admin.password}") String pass ){
                UserDetails admin= User.withUsername(user)
                       .password(encoder.encode(pass))
                       .roles("ADMIN").build();
                       return new InMemoryUserDetailsManager(admin); 

                
                           
                           }
  
  
}
