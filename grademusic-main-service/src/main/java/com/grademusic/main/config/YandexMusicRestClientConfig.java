package com.grademusic.main.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.http.client.ClientHttpRequestFactoryBuilder;
import org.springframework.boot.http.client.HttpClientSettings;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

import java.time.Duration;

@Configuration
@RequiredArgsConstructor
public class YandexMusicRestClientConfig {

    private final YandexMusicProperties yandexMusicProperties;

    @Bean
    public RestClient yandexMusicRestClient() {
        HttpClientSettings settings = HttpClientSettings.defaults()
                .withTimeouts(
                        Duration.ofMillis(yandexMusicProperties.connection().timeout().connect()),
                        Duration.ofMillis(yandexMusicProperties.connection().timeout().read()));

        ClientHttpRequestFactory requestFactory = ClientHttpRequestFactoryBuilder.detect().build(settings);

        return RestClient.builder()
                .requestFactory(requestFactory)
                .build();
    }
}
