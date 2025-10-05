package com.blossom.challenge.infrastructure.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import javax.crypto.SecretKey;
import java.util.Date;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

class JwtProviderTest {

    private JwtProvider jwtProvider;

    @BeforeEach
    void setUp() {
        jwtProvider = new JwtProvider();
    }

    @Test
    @DisplayName("Debe generar un token válido y poder extraer userId y username")
    void generateToken_and_extractClaims() {
        String username = "juan";
        Long userId = 99L;

        String token = jwtProvider.generateToken(username, userId);
        assertThat(token).isNotEmpty();

        Long extractedId = jwtProvider.extractUserId(token);
        assertThat(extractedId).isEqualTo(userId);

        String extractedUsername = jwtProvider.getUsernameFromToken(token);
        assertThat(extractedUsername).isEqualTo(username);
    }

    @Test
    @DisplayName("validateToken debe retornar true para token válido")
    void validateToken_valid() {
        String token = jwtProvider.generateToken("pepe", 1L);
        assertThat(jwtProvider.validateToken(token)).isTrue();
    }

    @Test
    @DisplayName("extractUserId debe lanzar excepción si token es inválido")
    void extractUserId_invalidToken() {
        assertThrows(JwtException.class, () -> jwtProvider.extractUserId("token.invalido"));
    }
}
