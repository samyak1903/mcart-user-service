package com.nagp.microservices.userservice.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;


@Configuration
@EnableWebSecurity
public class SecurityConfig {

	@Bean
	public SecurityFilterChain filterChain(HttpSecurity http) {
		http
				// Modern Spring Security 6 syntax uses lambdas and method references
				.cors(Customizer.withDefaults())
				.csrf(AbstractHttpConfigurer::disable) // Disable CSRF for stateless REST APIs
				.authorizeHttpRequests(auth -> auth
						// Lock all endpoints down
						.anyRequest().authenticated()
				)
				// Tell Spring to validate the JWT against the URL in your application.yaml
				.oauth2ResourceServer(oauth2 -> oauth2
						.jwt(Customizer.withDefaults())
				);

		return http.build();
	}
}
