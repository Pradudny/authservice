package com.company.authservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.company.authservice.service.AuthorizationRulesService;

@RestController
@RequestMapping("/api/authorization")
public class AuthorizationController {

    @Autowired
    private AuthorizationRulesService authorizationRulesService;

    @PostMapping("/authorize-user")
    public ResponseEntity<String> authorizeUser(
            @RequestParam String action,
            @RequestParam String resource,
            @RequestHeader("Authorization") String authorizationHeader,
            @RequestHeader("X-User-Email") String email) {

        try {
            String result = authorizationRulesService.authorizeUser(action, resource, authorizationHeader, email);
            return ResponseEntity.ok(result);
        } catch (RuntimeException ex) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("User not authorized");
        }
    }

}
