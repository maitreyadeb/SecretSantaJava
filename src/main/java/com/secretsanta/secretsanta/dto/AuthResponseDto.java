package com.secretsanta.secretsanta.dto;

// AuthResponseDto.java
public class AuthResponseDto {
    private String jwt;

    // Constructor and getters
    public AuthResponseDto(String jwt) {
        this.jwt = jwt;
    }

    public String getJwt() {
        return jwt;
    }
}
