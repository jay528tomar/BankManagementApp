package com.bank.authservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.oauth2.server.authorization.OAuth2AuthorizationServerConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class AuthorizationServerConfig {
@Bean
SecurityFilterChain authServerSecurityFilterCahin(HttpSecurity http) throws Exception{
	http
    .oauth2AuthorizationServer(
        authorizationServer ->
            authorizationServer.oidc(Customizer.withDefaults())
    );
	return http.csrf(csrf-> csrf.disable()).build();
	
}
}
