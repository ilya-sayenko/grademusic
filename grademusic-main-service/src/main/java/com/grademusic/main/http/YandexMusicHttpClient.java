package com.grademusic.main.http;

import com.grademusic.main.model.yandex_music.SearchAlbumYandexMusic;

public interface YandexMusicHttpClient {

    SearchAlbumYandexMusic albumSearch(String album, Long page);
}
