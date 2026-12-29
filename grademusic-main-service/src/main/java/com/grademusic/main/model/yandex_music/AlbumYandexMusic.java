package com.grademusic.main.model.yandex_music;

import java.util.List;

public record AlbumYandexMusic(

        Long id,

        String title,

        Long year,

        String releaseDate,

        List<ArtistYandexMusic> artists
) {
}
