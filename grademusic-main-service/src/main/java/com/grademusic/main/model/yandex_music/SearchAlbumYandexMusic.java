package com.grademusic.main.model.yandex_music;

import java.util.List;

public record SearchAlbumYandexMusic(
        Result result
) {

    public record Result(

            String type,

            Albums albums
    ) {
    }

    public record Albums(
            List<AlbumYandexMusic> results
    ){
    }
}
