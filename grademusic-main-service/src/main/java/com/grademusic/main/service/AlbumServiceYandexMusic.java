package com.grademusic.main.service;

import com.grademusic.main.controller.model.AlbumSearchRequest;
import com.grademusic.main.model.Album;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Primary
public class AlbumServiceYandexMusic implements AlbumService {


    @Override
    public List<Album> findAlbums(AlbumSearchRequest albumSearchRequest) {
        return List.of();
    }

    @Override
    public Album findAlbumById(String id) {
        return null;
    }

    @Override
    public List<Album> findAllAlbumsById(List<String> ids) {
        return List.of();
    }
}
