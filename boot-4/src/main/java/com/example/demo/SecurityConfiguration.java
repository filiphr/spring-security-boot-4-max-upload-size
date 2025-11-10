package com.example.demo;

import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.NullRememberMeServices;
import org.springframework.security.web.authentication.RememberMeServices;
import org.springframework.security.web.authentication.rememberme.TokenBasedRememberMeServices;

/**
 * @author Filip Hrisafov
 */
@Configuration(proxyBeanMethods = false)
@EnableWebSecurity
public class SecurityConfiguration {

	@Bean
	public SecurityFilterChain basicSecurity(HttpSecurity security, RememberMeServices rememberMeServices) {
		security.httpBasic(Customizer.withDefaults())
				.authorizeHttpRequests(authorize -> authorize.anyRequest().authenticated())
				.csrf(AbstractHttpConfigurer::disable)
				.rememberMe(rememberMe -> rememberMe.key("test")
						.rememberMeServices(rememberMeServices));

		return security.build();
	}

	@Bean
	@ConditionalOnProperty(prefix = "application", name = "remember-me", havingValue = "default", matchIfMissing = true)
	public RememberMeServices rememberMeServices(UserDetailsService userDetailsService) {
		return new TokenBasedRememberMeServices("test", userDetailsService);
	}

	@Bean
	@ConditionalOnProperty(prefix = "application", name = "remember-me", havingValue = "null")
	public RememberMeServices nullRememberMeServices() {
		return new NullRememberMeServices();
	}
}
