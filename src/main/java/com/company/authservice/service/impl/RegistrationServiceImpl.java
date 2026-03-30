package com.company.authservice.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.company.authservice.entity.User;
import com.company.authservice.payload.RegistrationRequestDto;
import com.company.authservice.repository.UserRepository;
import com.company.authservice.service.RegistrationService;

import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
public class RegistrationServiceImpl implements RegistrationService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public RegistrationRequestDto registerUser(RegistrationRequestDto request) {

        // check if user already exists
        if (userRepository.findByEmail(request.getEmail()) != null) {
            log.error("User already exist.", request.getEmail());
            throw new RuntimeException("User already exists");
        }

        // encode password
        String encodedPassword = passwordEncoder.encode(request.getPassword());

        // create user
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(encodedPassword);
        user.setUserFname(request.getUserFname());
        user.setUserLname(request.getUserLname());
        user.setPhoneNumber(request.getPhoneNumber());
        user.setDepartment(request.getDepartment());
        user.setBirthDate(request.getBirthDate());
        user.setAddress(request.getAddress());
        user.setCreatedBy(request.getCreatedBy());
        user.setCreatedDate(request.getCreatedDate());

        userRepository.save(user);
        log.info("User created successfully!", user.getEmail());

        return request;
    }
}
