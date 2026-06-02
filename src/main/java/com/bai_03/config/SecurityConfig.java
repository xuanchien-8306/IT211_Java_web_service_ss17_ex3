package com.bai_03.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    public InMemoryUserDetailsManager userDetailsService() {

        UserDetails po =
                User.withUsername("po")
                        .password("{noop}123")
                        .roles("PO")
                        .build();

        UserDetails sm =
                User.withUsername("sm")
                        .password("{noop}123")
                        .roles("SM")
                        .build();

        UserDetails dev =
                User.withUsername("dev1")
                        .password("{noop}123")
                        .roles("DEV")
                        .build();

        UserDetails qa =
                User.withUsername("qa1")
                        .password("{noop}123")
                        .roles("QA")
                        .build();

        return new InMemoryUserDetailsManager(
                po,
                sm,
                dev,
                qa
        );
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http
    ) throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth
                        .anyRequest()
                        .authenticated()
                )

                .httpBasic(Customizer.withDefaults());

        return http.build();
    }
}