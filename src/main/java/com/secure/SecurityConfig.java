package com.secure;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)

// 1
public class SecurityConfig {

	@Autowired
	private JwtFilter jwtFilter;

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

		http // basic authentication start
				.csrf(csrf -> csrf.disable()).authorizeHttpRequests(auth -> auth.requestMatchers("/hello").permitAll() // dont
																														// allow
																														// basic
																														// auth
																														// for
						.requestMatchers("/user/**").permitAll() // this end point
						/*
						 * .requestMatchers(HttpMethod.POST,"/rooms").hasAuthority("ROLE_ADMIN")
						 * .requestMatchers(HttpMethod.GET,"/rooms").hasAnyAuthority("ROLE_ADMIN",
						 * "ROLE_STAFF")
						 * .requestMatchers(HttpMethod.GET,"/rooms/**").hasAnyAuthority("ROLE_ADMIN",
						 * "ROLE_STAFF","ROLE_GUEST")
						 */
						.anyRequest().authenticated() // check all endpoints using basic auth
				) // basic authentication end
				.addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

		return http.build();
	}

	@Bean // 3
	public UserDetailsService userDetailsService() {
		return new UserService();
	}

	@Bean // 4
	public AuthenticationManager authenticationManager(UserDetailsService userDetailsService,
			PasswordEncoder passwordEncoder) {

		DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider(userDetailsService);

		daoAuthenticationProvider.setPasswordEncoder(passwordEncoder);
		return new ProviderManager(daoAuthenticationProvider);
	}

	@Bean // 5
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
}
