package com.grademusic.auth.config;

import lombok.RequiredArgsConstructor;
import org.redisson.Redisson;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class RedissonConfig {

    private final RedisConfig redisConfig;

    @Bean
    public RedissonClient redissonClient() {
        Config config = new Config();
        config.setUsername(redisConfig.username());
        config.setPassword(redisConfig.password());
        config.useSingleServer()
                .setAddress(redisConfig.url())
                .setConnectionPoolSize(1)
                .setConnectionMinimumIdleSize(1);

        return Redisson.create(config);
    }
}
