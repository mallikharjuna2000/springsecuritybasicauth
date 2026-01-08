package com.codegnan.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfigurer {

    @Bean
    public SecurityFilterChain securityFilter(HttpSecurity http) throws Exception {

        http
            .csrf(csrf -> csrf.disable())
            .authorizeHttpRequests(auth -> auth

                // PUBLIC URLs
                .requestMatchers("/login-check", "/contact").permitAll()

                // SECURED URLs (NO ROLES, only login)
                .requestMatchers("/balance", "/transfer").authenticated()

                // BLOCK everything else
                .anyRequest().denyAll()
            )
            // REST style authentication
            .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}
