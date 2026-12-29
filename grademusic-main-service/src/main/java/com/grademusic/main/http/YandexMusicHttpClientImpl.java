package com.grademusic.main.http;

import com.grademusic.main.config.YandexMusicProperties;
import com.grademusic.main.model.yandex_music.SearchAlbumYandexMusic;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

@Component
@RequiredArgsConstructor
public class YandexMusicHttpClientImpl implements YandexMusicHttpClient {

    private final YandexMusicProperties yandexMusicProperties;

    private final RestClient yandexMusicRestClient;

    @Override
    public SearchAlbumYandexMusic albumSearch(String album, Long page) {
         return yandexMusicRestClient.get()
                .uri(UriComponentsBuilder.fromUriString(yandexMusicProperties.baseUrl() + "/search")
                        .queryParam("text", album)
                        .queryParam("type", "album")
                        .queryParam("page", page)
                        .build()
                        .toUri())
                .retrieve()
                .body(SearchAlbumYandexMusic.class);
    }
}
