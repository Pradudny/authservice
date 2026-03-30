package com.company.authservice.service;

import com.company.authservice.payload.RegistrationRequestDto;

public interface RegistrationService {

    public RegistrationRequestDto registerUser(RegistrationRequestDto request);
}
