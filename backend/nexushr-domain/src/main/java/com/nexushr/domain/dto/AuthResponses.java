package com.nexushr.domain.dto;

public final class AuthResponses {

    private AuthResponses() {
    }

    public record TokenPair(
            String accessToken,
            String refreshToken,
            String tokenType,
            long expiresInSeconds
    ) {
    }

    public record AuthUser(
            Long id,
            String username,
            String email,
            String role
    ) {
    }
}

