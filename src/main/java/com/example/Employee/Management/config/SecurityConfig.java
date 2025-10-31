package com.example.Employee.Management.config;

import static org.springframework.security.config.Customizer.withDefaults;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.example.Employee.Management.Service.UserService;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
	UserService us;

	public SecurityConfig(UserService us) {
		this.us = us;
	}

	@Bean
	public SecurityFilterChain filterchain(HttpSecurity hs) throws Exception {
		hs.csrf(csrf -> csrf.disable())
				.authorizeHttpRequests(
						auth -> auth.requestMatchers( "/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**")
								.permitAll().requestMatchers("/signup").hasRole("ADMIN").requestMatchers("/emp/**")
								.hasAnyRole("ADMIN", "USER").anyRequest().authenticated())
				.userDetailsService(us).httpBasic(withDefaults());

		return hs.build();
	}

	@Bean
	public PasswordEncoder pasencode() {
		return new BCryptPasswordEncoder();
	}

}