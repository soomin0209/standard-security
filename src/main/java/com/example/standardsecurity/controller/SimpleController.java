package com.example.standardsecurity.controller;

import com.example.standardsecurity.security.CustomUserDetails;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SimpleController {

    @GetMapping("/public")
    public String publicApi(){
        return "this is public API";
    }

    @GetMapping("/private")
    public String privateApi(@AuthenticationPrincipal CustomUserDetails userDetails) {
        String userEmail = userDetails.getUsername();
        return "hello userEmail=" + userEmail;
    }
}