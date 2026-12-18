
package com.reloop.service;

import java.util.Locale;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.reloop.dto.RegistrationRequest;
import com.reloop.entity.Role;
import com.reloop.entity.User;
import com.reloop.entity.UserRole;
import com.reloop.repository.UserRepository;
import com.reloop.repository.UserRoleRepository;

@Service
public class UserRegistrationService {

    private final UserRepository userRepository;
    private final UserRoleRepository userRoleRepository;
    private final EmailOtpService emailOtpService;
    private final PasswordEncoder passwordEncoder;

    public UserRegistrationService(
            UserRepository userRepository,
            UserRoleRepository userRoleRepository,
            EmailOtpService emailOtpService,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.userRoleRepository = userRoleRepository;
        this.emailOtpService = emailOtpService;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public User registerUser(RegistrationRequest request) {

        // Normalize email.
        String email = request.email()
                .trim()
                .toLowerCase(Locale.ROOT);

        // Check password confirmation first.
        if (!request.password().equals(request.confirmPassword())) {
            throw new IllegalArgumentException(
                    "Password and confirm password do not match."
            );
        }

        // Check whether email is already registered.
        if (userRepository.findByEmail(email).isPresent()) {
            throw new IllegalArgumentException(
                    "An account with this email already exists."
            );
        }

        // Verify registration OTP.
        boolean verified = emailOtpService.verifyOtp(
                email,
                request.otp()
        );

        if (!verified) {
            throw new IllegalArgumentException(
                    "Invalid or expired OTP."
            );
        }

        // Create user account.
        User user = new User();
        user.setName(request.name().trim());
        user.setEmail(email);

        // Hash password before saving.
        user.setPasswordHash(
                passwordEncoder.encode(request.password())
        );

        User savedUser = userRepository.save(user);

        // Assign the permitted registration role.
        Role roleName = Role.valueOf(request.role());

        if (roleName != Role.SUPPLIER
                && roleName != Role.BUYER) {
            throw new IllegalArgumentException(
                    "Invalid registration role."
            );
        }

        UserRole userRole = new UserRole();
        userRole.setUser(savedUser);
        userRole.setRole(roleName);

        userRoleRepository.save(userRole);

        return savedUser;
    }
}
