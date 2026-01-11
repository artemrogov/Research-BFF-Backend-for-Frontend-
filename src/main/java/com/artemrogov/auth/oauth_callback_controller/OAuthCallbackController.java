package com.artemrogov.auth.oauth_callback_controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping(path = "/result-callback")
public class OAuthCallbackController {

    @GetMapping
    public String getAccessTokensResultCallback() {
        return "result callback";
    }
}
