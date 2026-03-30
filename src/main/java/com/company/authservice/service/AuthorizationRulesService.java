package com.company.authservice.service;

public interface AuthorizationRulesService {
    String authorizeUser(String action, String resource, String authorizationHeader, String email);

}
