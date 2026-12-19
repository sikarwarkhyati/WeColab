package com.backend.WeColab.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.backend.WeColab.security.Authentication;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final Authentication authentication;

    public AuthController(Authentication authentication) {
        this.authentication = authentication;
    }

}
