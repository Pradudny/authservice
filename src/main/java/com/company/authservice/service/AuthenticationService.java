package com.company.authservice.service;

import com.company.authservice.payload.LoginRequest;

public interface AuthenticationService {

    public String login(LoginRequest loginRequest);
}
