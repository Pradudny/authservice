package com.company.authservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.oauth2.client.OAuth2ClientProperties.Registration;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.company.authservice.payload.RegistrationRequestDto;
import com.company.authservice.service.RegistrationService;

@RestController
@RequestMapping("/api/registration")
public class RegistrationController {

    @Autowired
    private RegistrationService registrationService;

    @PostMapping("/register-user")
    public ResponseEntity<RegistrationRequestDto> registerUser(@RequestBody RegistrationRequestDto request) {
        // Implement registration logic here

        RegistrationRequestDto result = registrationService.registerUser(request);

        return ResponseEntity.ok().body(result);
    }
}
