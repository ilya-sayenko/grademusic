package com.grademusic.main.config;

import com.grademusic.main.common.config.Connection;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "grade-music.yandex-music")
public record YandexMusicProperties(
        String baseUrl,
        Connection connection
) {
}
