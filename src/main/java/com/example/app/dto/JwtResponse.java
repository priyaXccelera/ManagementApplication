package com.example.app.dto;

public class JwtResponse {
    private String token;
    private String tokenType = "Bearer";
    private long expiresInSeconds;
    private UserResponse user;
    public JwtResponse(String token, long expiresInSeconds, UserResponse user) { this.token = token; this.expiresInSeconds = expiresInSeconds; this.user = user; }
    public String getToken() { return token; }
    public String getTokenType() { return tokenType; }
    public long getExpiresInSeconds() { return expiresInSeconds; }
    public UserResponse getUser() { return user; }
}
