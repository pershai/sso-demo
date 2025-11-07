package com.softteco.ssodemo.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

import static org.springframework.security.config.Customizer.withDefaults;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(authorize -> authorize
                        /* Разрешаем доступ к главной странице "/" всем */
                        .requestMatchers("/").permitAll()
                        // Все остальные запросы (например, /profile) требуют аутентификации
                        .anyRequest().authenticated()
                )
                // Включаем логин через OIDC (Keycloak) со стандартными настройками
                .oauth2Login(withDefaults());

        return http.build();
    }
}