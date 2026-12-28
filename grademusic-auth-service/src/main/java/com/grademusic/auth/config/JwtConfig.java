package com.grademusic.auth.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.time.Duration;

@ConfigurationProperties(prefix = "grade-music.jwt")
public record JwtConfig(

        String secretKey,

        Duration expiration,

        Duration refreshExpiration
) {
}
