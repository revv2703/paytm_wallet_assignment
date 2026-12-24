package com.payzo.wallet.api.config;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.payzo.wallet.config.JwtTokenService;
import io.jsonwebtoken.JwtException;
import org.junit.jupiter.api.Test;

class JwtTokenServiceTest {

    private static final String SECRET = "ZGV2LW9ubHktcGF5em8tam90LXNpZ25pbmcta2V5LW11c3QtYmUtbG9uZw==";

    @Test
    void createdTokenReturnsItsSignedSubject() {
        JwtTokenService tokenService = new JwtTokenService(SECRET, 3_600_000L);
        String token = tokenService.createToken("user-1");

        assertThat(tokenService.getUserId(token)).isEqualTo("user-1");
    }

    @Test
    void rejectsTokenWithModifiedSignature() {
        JwtTokenService tokenService = new JwtTokenService(SECRET, 3_600_000L);
        String token = tokenService.createToken("user-1");
        String modifiedToken = token.substring(0, token.length() - 1)
                + (token.endsWith("a") ? "b" : "a");

        assertThatThrownBy(() -> tokenService.getUserId(modifiedToken))
                .isInstanceOf(JwtException.class);
    }
}