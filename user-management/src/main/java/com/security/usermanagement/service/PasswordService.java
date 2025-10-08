package com.security.usermanagement.service;

import com.security.usermanagement.config.SecurityProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class PasswordService {
    private final SecurityProperties securityProperties;
    private final BCryptPasswordEncoder passwordEncoder;

    @Autowired
    public PasswordService(final SecurityProperties securityProperties,
                           final BCryptPasswordEncoder passwordEncoder) {
        this.securityProperties = securityProperties;
        this.passwordEncoder = passwordEncoder;
    }

    public String encodePassword(final String rawPassword) {
        return this.passwordEncoder.encode(rawPassword);
    }

    public boolean matchesPassword(final String rawPassword, final String encodedPassword) {
        return this.passwordEncoder.matches(rawPassword, encodedPassword);
    }

    public boolean isPasswordValid(final String password) {
        if (password == null || password.length() < this.securityProperties.getPassword().minLength()) {
            return false;
        }

        if (this.securityProperties.getPassword().requiredUppercase()
                && !password.matches(".*[A-Z].*")) {
            return false;
        }

        if (this.securityProperties.getPassword().requiredSpecialCharacter()
                && !password.matches(".*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?].*")) {
            return false;
        }

        return true;
    }

    public String getPasswordPolicyDescription() {
        final StringBuilder policy = new StringBuilder("Password must be at least ")
                .append(this.securityProperties.getPassword().minLength())
                .append(" characters long");

        if (this.securityProperties.getPassword().requiredUppercase()) {
            policy.append(", include at least one uppercase letter");
        }

        if (this.securityProperties.getPassword().requiredSpecialCharacter()) {
            policy.append(", include at least one special character");
        }

        return policy.toString();
    }
}
