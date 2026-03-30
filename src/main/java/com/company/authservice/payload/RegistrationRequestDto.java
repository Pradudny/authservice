package com.company.authservice.payload;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;

import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.RequiredArgsConstructor;

@Data
@RequiredArgsConstructor
public class RegistrationRequestDto {

    @Digits(integer = 10, fraction = 0, message = "User ID must be a valid number")
    private int userId;

    @NotBlank(message = "First name is required")
    // @Pattern(regexp = "[a-zA-Z]$", message = "First name can only contain
    // letters")
    private String userFname;

    @NotBlank(message = "Last name is required")
    // @Pattern(regexp = "[a-zA-Z]$", message = "Last name can only contain
    // letters")
    private String userLname;

    @NotBlank(message = "Department is required")
    @Pattern(regexp = "^[a-zA-Z 0-9]+$", message = "Department can only contain letters and spaces")
    private String department;

    @NotBlank(message = "Birth date is required")
    private LocalDate birthDate;

    @NotBlank(message = "Address is required")
    private String address;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;

    @NotBlank(message = "Password is required")
    private String password;

    @Pattern(regexp = "^[0-9]{10}$", message = "phone number must be 10 digits")
    private String phoneNumber;

    private String createdBy;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate createdDate;
}
