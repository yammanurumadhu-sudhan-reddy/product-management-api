package com.zest.product.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "refresh_token",
       indexes = {
           @Index(name = "idx_refresh_token_value", columnList = "token_value", unique = true),
           @Index(name = "idx_refresh_token_user", columnList = "user_id")
       })
public class RefreshToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "token_value", nullable = false, unique = true, length = 120)
    private String tokenValue;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(nullable = false)
    private Instant expiresAt;

    @Column(nullable = false)
    private boolean revoked;

    public Long getId() { return id; }
    public String getTokenValue() { return tokenValue; }
    public User getUser() { return user; }
    public Instant getExpiresAt() { return expiresAt; }
    public boolean isRevoked() { return revoked; }
    public void setId(Long id) { this.id = id; }
    public void setTokenValue(String tokenValue) { this.tokenValue = tokenValue; }
    public void setUser(User user) { this.user = user; }
    public void setExpiresAt(Instant expiresAt) { this.expiresAt = expiresAt; }
    public void setRevoked(boolean revoked) { this.revoked = revoked; }
}
