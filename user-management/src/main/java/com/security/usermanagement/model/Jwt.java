package com.security.usermanagement.model;

public record Jwt(String secret,
                  long expirationMs) {
}
