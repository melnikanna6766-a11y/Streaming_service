package com.github.melnikanna6766a11y.streaming_service.services;

import com.github.melnikanna6766a11y.streaming_service.entity.Album;
import com.github.melnikanna6766a11y.streaming_service.entity.Track;
import com.github.melnikanna6766a11y.streaming_service.repositories.AlbumsRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class AlbumService {
    private final AlbumsRepository albumsRepository;

    public AlbumService(AlbumsRepository albumsRepository) {
        this.albumsRepository = albumsRepository;
    }

    public Album getAlbumById(long id) {
        return albumsRepository.findById(id).orElseThrow();
    }

    public void saveAlbum(Album album, Set<Track> tracks) {
        album.setTracks(tracks);
        albumsRepository.save()
    }
}
