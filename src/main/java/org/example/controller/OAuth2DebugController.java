package org.example.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/oauth2-debug")
public class OAuth2DebugController {

    @GetMapping("/token-vs-userinfo")
    public Map<String, Object> showTokenVsUserInfo(
            @AuthenticationPrincipal OAuth2User oauth2User,
            @RegisteredOAuth2AuthorizedClient("github") OAuth2AuthorizedClient authorizedClient) {

        Map<String, Object> response = new HashMap<>();

        // Informacje o tokenie
        Map<String, Object> tokenInfo = new HashMap<>();
        if (authorizedClient != null) {
            tokenInfo.put("access_token_value", authorizedClient.getAccessToken().getTokenValue());
            tokenInfo.put("token_type", authorizedClient.getAccessToken().getTokenType().getValue());
            tokenInfo.put("scopes", authorizedClient.getAccessToken().getScopes());
            tokenInfo.put("expires_at", authorizedClient.getAccessToken().getExpiresAt());
        }
        response.put("token_info", tokenInfo);

        // Informacje o użytkowniku (pobrane przez Spring Security z GitHub API)
        Map<String, Object> userInfo = new HashMap<>();
        if (oauth2User != null) {
            userInfo.put("login", oauth2User.getAttribute("login"));
            userInfo.put("name", oauth2User.getAttribute("name"));
            userInfo.put("email", oauth2User.getAttribute("email"));
            userInfo.put("avatar_url", oauth2User.getAttribute("avatar_url"));
            userInfo.put("id", oauth2User.getAttribute("id"));
            userInfo.put("bio", oauth2User.getAttribute("bio"));
            userInfo.put("location", oauth2User.getAttribute("location"));
            userInfo.put("company", oauth2User.getAttribute("company"));
        }
        response.put("user_info", userInfo);

        // Wyjaśnienie
        response.put("explanation", Map.of(
            "token", "Token to tylko klucz dostępu - nie zawiera danych użytkownika",
            "user_info", "Dane użytkownika są pobierane osobnym zapytaniem do GitHub API przy użyciu tokena",
            "process", "1. GitHub zwraca token -> 2. Spring Security używa token do wywołania /user API -> 3. Otrzymuje dane użytkownika"
        ));

        return response;
    }

    @GetMapping("/github-api-calls")
    public Map<String, Object> explainGithubApiCalls() {
        return Map.of(
            "what_happens_behind_scenes", Map.of(
                "step1", "GitHub zwraca access_token po autoryzacji",
                "step2", "Spring Security automatycznie wywołuje: GET https://api.github.com/user",
                "step3", "GitHub API zwraca JSON z danymi użytkownika (na podstawie zakresów)",
                "step4", "Spring Security tworzy OAuth2User z tych danych"
            ),
            "scopes_mapping", Map.of(
                "read:user", "Pozwala na odczyt podstawowych informacji profilu z /user endpoint",
                "user:email", "Pozwala na odczyt adresu email z /user endpoint"
            ),
            "token_vs_data", Map.of(
                "token", "Tylko autoryzacja - jak klucz do sejfu",
                "user_data", "Rzeczywiste informacje pobrane z API - jak zawartość sejfu"
            )
        );
    }
}
