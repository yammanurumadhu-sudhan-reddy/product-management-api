package com.zest.product.service;

import com.zest.product.dto.auth.*;
import com.zest.product.entity.*;
import com.zest.product.exception.BadRequestException;
import com.zest.product.repository.*;
import com.zest.product.security.JwtService;
import java.time.Instant;
import java.time.Duration;
import java.util.UUID;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {
    private final UserRepository users;
    private final RefreshTokenRepository refreshTokens;
    private final PasswordEncoder encoder;
    private final JwtService jwt;
    private final AuthenticationManager authenticationManager;

    public AuthService(UserRepository users, RefreshTokenRepository refreshTokens, PasswordEncoder encoder,
                       JwtService jwt, AuthenticationManager authenticationManager) {
        this.users=users; this.refreshTokens=refreshTokens; this.encoder=encoder; this.jwt=jwt;
        this.authenticationManager=authenticationManager;
    }

    @Transactional
    public void register(RegisterRequest request) {
        if (users.existsByUsername(request.username()))
            throw new BadRequestException("Username already exists");
        users.save(new User(request.username(), encoder.encode(request.password()), Role.USER));
    }

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.username(), request.password()));
        User user = users.findByUsername(request.username()).orElseThrow();
        return issueTokens(user);
    }

    @Transactional
    public AuthResponse refresh(RefreshRequest request) {
        RefreshToken current = refreshTokens.findByTokenValue(request.refreshToken())
            .orElseThrow(() -> new BadRequestException("Invalid refresh token"));

        if (current.isRevoked() || current.getExpiresAt().isBefore(Instant.now()))
            throw new BadRequestException("Refresh token is expired or revoked");

        // Rotation: revoke old token before issuing a new pair.
        current.setRevoked(true);
        refreshTokens.save(current);
        return issueTokens(current.getUser());
    }

    @Transactional
    public void logout(String refreshToken) {
        refreshTokens.findByTokenValue(refreshToken).ifPresent(t -> {
            t.setRevoked(true);
            refreshTokens.save(t);
        });
    }

    private AuthResponse issueTokens(User user) {
        String access = jwt.generateAccessToken(user.getUsername(), user.getRole().name());
        RefreshToken token = new RefreshToken();
        token.setTokenValue(UUID.randomUUID().toString() + UUID.randomUUID());
        token.setUser(user);
        token.setExpiresAt(Instant.now().plus(Duration.ofDays(7)));
        token.setRevoked(false);
        refreshTokens.save(token);
        return new AuthResponse(access, token.getTokenValue(), "Bearer");
    }
}
