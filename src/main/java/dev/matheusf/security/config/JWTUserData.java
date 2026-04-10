package dev.matheusf.security.config;

import lombok.Builder;

@Builder
public record JWTUserData(Long userID, String email) {
}
