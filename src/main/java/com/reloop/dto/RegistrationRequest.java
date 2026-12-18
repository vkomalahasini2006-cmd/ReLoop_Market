
package com.reloop.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record RegistrationRequest(

    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name cannot exceed 100 characters")
    String name,

    @NotBlank(message = "Email is required")
    @Email(message = "Enter a valid email address")
    @Size(max = 150)
    String email,

    @NotBlank(message = "Password is required")
    @Size(min = 8, max = 72,
          message = "Password must be between 8 and 72 characters")
    String password,

    @NotBlank(message = "Confirm password is required")
    @Size(min = 8, max = 72,
          message = "Confirm password must be between 8 and 72 characters")
    String confirmPassword,

    @NotBlank(message = "Role is required")
    @Pattern(regexp = "SUPPLIER|BUYER",
             message = "Role must be SUPPLIER or BUYER")
    String role,

    @NotBlank(message = "OTP is required")
    @Pattern(regexp = "\\d{6}",
             message = "OTP must contain exactly 6 digits")
    String otp

) {}
