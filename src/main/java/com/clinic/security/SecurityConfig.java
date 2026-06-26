package com.clinic.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.authentication.dao.DaoAuthenticationProvider;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;

import org.springframework.security.core.userdetails.UserDetailsService;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    private final CustomUserDetailsService
            customUserDetailsService;

    public SecurityConfig(
            CustomUserDetailsService
                    customUserDetailsService) {

        this.customUserDetailsService =
                customUserDetailsService;
    }

    @Bean
    public UserDetailsService userDetailsService() {

        return customUserDetailsService;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {

        return new BCryptPasswordEncoder();
    }

    @Bean
    public DaoAuthenticationProvider
    authenticationProvider() {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider();

        provider.setUserDetailsService(
                userDetailsService());

        provider.setPasswordEncoder(
                passwordEncoder());

        return provider;
    }

    @Bean
    public SecurityFilterChain
    securityFilterChain(HttpSecurity http)
            throws Exception {

        http

                .csrf(csrf -> csrf.disable())

                .authenticationProvider(
                        authenticationProvider())

                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(
                                "/",
                                "/login",
                                "/register",
                                "/savePatient",
                                "/doctorRegister",
                                "/saveDoctor",
                                "/css/**"
                        )

                        .permitAll()

                        .requestMatchers("/admin/**")
                        .hasRole("ADMIN")

                        .requestMatchers("/doctor/**")
                        .hasRole("DOCTOR")

                        .requestMatchers("/patient/**")
                        .hasRole("PATIENT")

                        .anyRequest()

                        .authenticated()
                )

                .formLogin(login -> login

                        .loginPage("/login")

                        .usernameParameter(
                                "username")

                        .passwordParameter(
                                "password")

                        .successHandler((request,
                                         response,
                                         authentication) -> {

                            boolean isAdmin =
                                    authentication
                                            .getAuthorities()
                                            .stream()
                                            .anyMatch(a ->
                                                    a.getAuthority()
                                                            .equals(
                                                                    "ROLE_ADMIN"));

                            boolean isDoctor =
                                    authentication
                                            .getAuthorities()
                                            .stream()
                                            .anyMatch(a ->
                                                    a.getAuthority()
                                                            .equals(
                                                                    "ROLE_DOCTOR"));

                            if (isAdmin) {

                                response.sendRedirect(
                                        "/admin/dashboard");

                            } else if (isDoctor) {

                                response.sendRedirect(
                                        "/doctor/dashboard");

                            } else {

                                response.sendRedirect(
                                        "/patient/dashboard");
                            }
                        })

                        .failureUrl(
                                "/login?error")

                        .permitAll()
                )

                .logout(logout -> logout

                        .logoutSuccessUrl("/")

                        .permitAll()
                );

        return http.build();
    }
}