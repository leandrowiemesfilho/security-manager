package com.security.usermanagement.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SecurityManagerService {
    private final JwtTokenService jwtTokenService;
    private final PasswordService passwordService;

    @Autowired
    public SecurityManagerService(final JwtTokenService jwtTokenService,
                                  final PasswordService passwordService) {
        this.jwtTokenService = jwtTokenService;
        this.passwordService = passwordService;
    }

    public String generateToken(final String username) {
        return this.jwtTokenService.generateToken(username);
    }

    public boolean validateToken(final String token) {
        return this.jwtTokenService.validateToken(token);
    }

    public String getUsernameFromToken(final String token) {
        return this.jwtTokenService.getUsernameFromToken(token);
    }

    public String encodePassword(final String rawPassword) {
        return this.passwordService.encodePassword(rawPassword);
    }

    public boolean matchesPassword(final String rawPassword, final String encodedPassword) {
        return this.passwordService.matchesPassword(rawPassword, encodedPassword);
    }

    public boolean isPasswordValid(final String password) {
        return this.passwordService.isPasswordValid(password);
    }

    public String getPasswordPolicyDescription() {
        return this.passwordService.getPasswordPolicyDescription();
    }
}