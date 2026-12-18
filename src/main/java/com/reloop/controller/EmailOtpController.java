
package com.reloop.controller;

import java.util.Locale;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import com.reloop.dto.RegistrationRequest;
import com.reloop.entity.User;
import com.reloop.repository.UserRepository;
import com.reloop.security.JwtService;
import com.reloop.service.EmailOtpService;
import com.reloop.service.UserRegistrationService;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

@RestController
@RequestMapping("/api/auth")
public class EmailOtpController {

    private final EmailOtpService emailOtpService;
    private final UserRegistrationService registrationService;
    private final UserRepository userRepository;
    private final UserDetailsService userDetailsService;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    public EmailOtpController(
            EmailOtpService emailOtpService,
            UserRegistrationService registrationService,
            UserRepository userRepository,
            UserDetailsService userDetailsService,
            JwtService jwtService,
            PasswordEncoder passwordEncoder) {

        this.emailOtpService = emailOtpService;
        this.registrationService = registrationService;
        this.userRepository = userRepository;
        this.userDetailsService = userDetailsService;
        this.jwtService = jwtService;
        this.passwordEncoder = passwordEncoder;
    }

    // Request DTO for sending OTP.
    public record OtpRequest(
            @NotBlank(message = "Email is required")
            @Email(message = "Enter a valid email address")
            String email
    ) {}

    // Request DTO for login.
    public record LoginRequest(
            @NotBlank(message = "Email is required")
            @Email(message = "Enter a valid email address")
            String email,

            @NotBlank(message = "Password is required")
            String password
    ) {}

    // Send registration OTP.
    @PostMapping("/register/send-otp")
    public ResponseEntity<?> sendRegistrationOtp(
            @Valid @RequestBody OtpRequest request) {

        String email = request.email()
                .trim()
                .toLowerCase(Locale.ROOT);

        if (userRepository.findByEmail(email).isEmpty()) {
            emailOtpService.generateAndSendOtp(email);
        }

        return ResponseEntity.ok(Map.of(
                "message",
                "If this email is available for registration, an OTP has been sent."
        ));
    }

    // Register user after OTP verification.
    @PostMapping("/register/verify-otp")
    public ResponseEntity<?> register(
            @Valid @RequestBody RegistrationRequest request) {

        try {
            User user = registrationService.registerUser(request);

            UserDetails userDetails =
                    userDetailsService.loadUserByUsername(user.getEmail());

            String token = jwtService.generateToken(userDetails);

            return ResponseEntity.status(HttpStatus.CREATED).body(
                    Map.of(
                            "message", "Registration successful.",
                            "token", token,
                            "tokenType", "Bearer",
                            "userId", user.getId(),
                            "name", user.getName(),
                            "email", user.getEmail()
                    )
            );

        } catch (IllegalArgumentException exception) {
            return ResponseEntity.badRequest().body(
                    Map.of("message", exception.getMessage())
            );
        }
    }

    // Login user.
    @PostMapping("/login")
    public ResponseEntity<?> login(
            @Valid @RequestBody LoginRequest request) {

        String email = request.email()
                .trim()
                .toLowerCase(Locale.ROOT);

        User user = userRepository.findByEmail(email)
                .orElse(null);

        // Check email and password.
        if (user == null ||
                !passwordEncoder.matches(
                        request.password(),
                        user.getPasswordHash())) {

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(
                    Map.of("message", "Invalid email or password.")
            );
        }

        // Load user details and authorities.
        UserDetails userDetails =
                userDetailsService.loadUserByUsername(email);

        // Generate JWT after successful authentication.
        String token = jwtService.generateToken(userDetails);

        return ResponseEntity.ok(
                Map.of(
                        "message", "Login successful.",
                        "token", token,
                        "tokenType", "Bearer",
                        "userId", user.getId(),
                        "name", user.getName(),
                        "email", user.getEmail()
                )
        );
    }
}
