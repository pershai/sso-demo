package com.softteco.ssodemo.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WebController {

    // Эта страница доступна всем
    @GetMapping("/")
    public String home() {
        return "Добро пожаловать! <a href=\"/profile\">Войти в профиль</a>";
    }

    // Эта страница защищена (anyRequest().authenticated())
    @GetMapping("/profile")
    public String profile(@AuthenticationPrincipal OidcUser oidcUser) {
        // Spring Security автоматически внедрит аутентифицированного пользователя
        // Мы можем получить его имя, email и другие "claims" из токена.

        String name = oidcUser.getGivenName();
        if (name == null) {
            name = oidcUser.getName(); // Имя пользователя (логин)
        }
        String email = oidcUser.getEmail();

        return "<h1>Профиль</h1>" +
               "<p>Вы вошли как: " + name + "</p>" +
               "<p>Email: " + email + "</p>";
    }
}