package com.artemrogov.auth.oauth_callback_controller;

import com.artemrogov.auth.dto.OAuthResultCallback;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClient;
import org.springframework.security.oauth2.client.annotation.RegisteredOAuth2AuthorizedClient;
import org.springframework.security.oauth2.core.OAuth2AccessToken;
import org.springframework.security.oauth2.core.OAuth2RefreshToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@Slf4j
@RestController
public class OAuthCallbackController {


     // TODO: Возврат токена (только для отладки!)
    @GetMapping(path = "/result-callback")
    public ResponseEntity<OAuthResultCallback> getAccessTokensResultCallback(@RegisteredOAuth2AuthorizedClient("keycloak") OAuth2AuthorizedClient authorizedClient) {
        OAuth2AccessToken accessToken = authorizedClient.getAccessToken();
        OAuth2RefreshToken refreshToken = authorizedClient.getRefreshToken();
        OAuthResultCallback resultCallback = new OAuthResultCallback(accessToken.getTokenValue(), Objects.requireNonNull(refreshToken).getTokenValue());
        return ResponseEntity.ok(resultCallback);
    }
}
