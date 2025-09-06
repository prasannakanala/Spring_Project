package com.vilt.saraswati.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "auth_tokens")
public class AuthToken {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "auth_id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @Column(name= "token" ,columnDefinition = "TEXT", nullable = false)
    private String token;

    @Column(name="issued_at",nullable = false)
    private LocalDateTime issuedAt;

    @Column(name="expires_at",nullable = false)
    private LocalDateTime expiresAt;

    @Column(name="revoked",nullable = false)
    private boolean revoked = false;
    
    
 // Getters and setters

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public LocalDateTime getIssuedAt() {
		return issuedAt;
	}

	public void setIssuedAt(LocalDateTime issuedAt) {
		this.issuedAt = issuedAt;
	}

	public LocalDateTime getExpiresAt() {
		return expiresAt;
	}

	public void setExpiresAt(LocalDateTime expiresAt) {
		this.expiresAt = expiresAt;
	}

	public boolean isRevoked() {
		return revoked;
	}

	public void setRevoked(boolean revoked) {
		this.revoked = revoked;
	}

	public AuthToken(Long id, User user, String token, LocalDateTime issuedAt, LocalDateTime expiresAt,
			boolean revoked) {
		super();
		this.id = id;
		this.user = user;
		this.token = token;
		this.issuedAt = issuedAt;
		this.expiresAt = expiresAt;
		this.revoked = revoked;
	}

    
}

