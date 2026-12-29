package com.grademusic.auth.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "grade-music.redis")
public record RedisProperties(

        String url,

        String username,

        String password
) {
}
