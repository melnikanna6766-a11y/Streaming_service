package com.github.melnikanna6766a11y.streaming_service.controllers;

import com.github.melnikanna6766a11y.streaming_service.dto.AlbumResponse;
import com.github.melnikanna6766a11y.streaming_service.dto.TrackDto;
import com.github.melnikanna6766a11y.streaming_service.mappers.AlbumMapper;
import com.github.melnikanna6766a11y.streaming_service.services.AlbumService;
import jakarta.annotation.security.RolesAllowed;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
    @PostMapping("/{id}")
    public ResponseEntity<String> editAlbum(@PathVariable long id, @RequestBody AlbumResponse album) {
        albumService.createAlbum(album);
        return ResponseEntity.ok("ok");
    }

    @RolesAllowed("ARTIST")
    @PostMapping("")
    public ResponseEntity<String> createAlbum(@RequestBody AlbumResponse album) {
        albumService.createAlbum(album);
        return ResponseEntity.ok("ok");
    }

    @PostMapping("/{id}")
    public ResponseEntity<String> addTrackInAlbum(@RequestBody TrackDto trackDto, @PathVariable long id) {
        albumService.addTrackInAlbum(trackDto, id);
        return ResponseEntity.ok("ok");
    }
}
