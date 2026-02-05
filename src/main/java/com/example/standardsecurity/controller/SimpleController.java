package com.example.standardsecurity.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SimpleController {

    @GetMapping("/public")
    public String publicApi(){
        return "this is public API";
    }

    @GetMapping("/private")
    public String privateApi(Authentication authentication) {
        String userEmail = (String) authentication.getPrincipal();
        return "hello userEmail=" + userEmail;
    }
}