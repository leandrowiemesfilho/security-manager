package com.security.usermanagement.model;

public record Password(int minLength,
                       boolean requiredUppercase,
                       boolean requiredSpecialCharacter) {
}
