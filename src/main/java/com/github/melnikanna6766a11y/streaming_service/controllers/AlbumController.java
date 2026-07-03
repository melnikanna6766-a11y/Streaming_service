package com.github.melnikanna6766a11y.streaming_service.controllers;

import com.github.melnikanna6766a11y.streaming_service.dto.AlbumResponse;
import com.github.melnikanna6766a11y.streaming_service.entity.Album;
import com.github.melnikanna6766a11y.streaming_service.entity.Track;
import com.github.melnikanna6766a11y.streaming_service.mappers.AlbumMapper;
import com.github.melnikanna6766a11y.streaming_service.services.AlbumService;
import jakarta.annotation.security.RolesAllowed;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

@RestController
@RequestMapping("/streaming_service/album")
public class AlbumController {
    private final AlbumMapper albumMapper;
    private final AlbumService albumService;

    public AlbumController(AlbumService albumService, AlbumMapper albumMapper) {
        this.albumService = albumService;
        this.albumMapper = albumMapper;
    }

    @GetMapping("/{id}")
    public AlbumResponse getAlbum(@PathVariable long id) {
        return albumMapper.toAlbumResponse(albumService.getAlbumById(id));
    }

    @RolesAllowed("ARTIST")
    @PostMapping("")
    public void saveAlbum(@RequestParam Set<Track> tracks, @RequestParam String albumName) {
        albumService.saveAlbum(album, tracks);
    }
}
