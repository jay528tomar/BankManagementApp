package com.bank.configserver.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class securityConfig {
@Bean
SecurityFilterChain filterChain(HttpSecurity http) throws Exception{
		http.csrf(csrf -> csrf.disable()).authorizeHttpRequests(auth -> auth.anyRequest().authenticated())
		.httpBasic(Customizer.withDefaults());
//		here we have disabled csrf as the config.server is a rest based service
//		through authorizeHttpRequest we set authorization rules like to access any endpoint in this application
//		we require authorization
//		httpBasic helps the client to send username and password to send in http header

		return http.build();
//      http.build() convert http object into SecurityFilterChain object
}
}
