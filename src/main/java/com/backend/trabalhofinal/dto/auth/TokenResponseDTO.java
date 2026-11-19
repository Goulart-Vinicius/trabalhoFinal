package com.backend.trabalhofinal.dto.auth;

public record TokenResponseDTO(
    String type,
    String token,
    Long expiresInMillis,
    String email,
    String role
) {
    public TokenResponseDTO(String token, Long expiresInMillis, String email, String role) {
        this("Bearer", token, expiresInMillis, email, role);
    }
}
