package com.artemrogov.auth.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/api/security-test/")
public class ApiSecurityTestController {

    @GetMapping
    public String getTestInfo(){
        return "test ok";
    }
}
