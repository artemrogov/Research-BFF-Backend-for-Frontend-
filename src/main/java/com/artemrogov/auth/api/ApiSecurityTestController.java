package com.artemrogov.auth.api;

import com.artemrogov.auth.dto.ProfileDataResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping(path = "/api/security-test")
public class ApiSecurityTestController {

    @GetMapping
    public ResponseEntity<ProfileDataResponse> getProfileData(JwtAuthenticationToken auth){
        ProfileDataResponse profileDataResponse = new ProfileDataResponse(
                UUID.fromString(auth.getTokenAttributes().get("sub").toString()),
                auth.getTokenAttributes().get("email").toString(),
                auth.getTokenAttributes().get("preferred_username").toString()
        );
        return ResponseEntity.ok(profileDataResponse);
    }
}
