package com.payzo.wallet.api.controller;

import com.payzo.wallet.common.dto.TokenRequest;
import com.payzo.wallet.common.dto.TokenResponse;
import com.payzo.wallet.config.JwtTokenService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.context.annotation.Profile;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Profile("dev")
@RequestMapping("/auth")
@Tag(name = "Authentication", description = "Bearer token generation APIs")
public class AuthController {

    private final JwtTokenService jwtTokenService;

    public AuthController(JwtTokenService jwtTokenService) {
        this.jwtTokenService = jwtTokenService;
    }

    @PostMapping("/token")
    @Operation(summary = "Generate a signed bearer token for a user ID")
    public ResponseEntity<TokenResponse> createToken(@RequestBody TokenRequest request) {
        if (request == null || request.userId() == null || request.userId().isBlank()) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(new TokenResponse(jwtTokenService.createToken(request.userId().trim())));
    }
}
