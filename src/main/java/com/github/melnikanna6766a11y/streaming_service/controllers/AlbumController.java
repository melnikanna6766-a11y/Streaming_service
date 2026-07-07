package com.github.melnikanna6766a11y.streaming_service.controllers;

import com.github.melnikanna6766a11y.streaming_service.dto.AlbumResponse;
import com.github.melnikanna6766a11y.streaming_service.dto.TrackDto;
import com.github.melnikanna6766a11y.streaming_service.mappers.AlbumMapper;
import com.github.melnikanna6766a11y.streaming_service.services.AlbumService;
import jakarta.annotation.security.RolesAllowed;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/album")
@AllArgsConstructor
public class AlbumController {
    private final AlbumMapper albumMapper;
    private final AlbumService albumService;

    @GetMapping("/{id}")
    public AlbumResponse getAlbum(@PathVariable long id) {
        return albumMapper.toAlbumResponse(albumService.getAlbumById(id));
    }

    @RolesAllowed("ARTIST")
    @PostMapping("/{id}")
    public void editAlbum(@PathVariable long id, @RequestBody AlbumResponse album) {
        albumService.createAlbum(album);
    }

    @RolesAllowed("ARTIST")
    @PostMapping
    public void createAlbum(@RequestBody AlbumResponse album) {
        albumService.createAlbum(album);
    }

    @PostMapping("/{id}")
    public void addTrackInAlbum(@RequestBody TrackDto trackDto, @PathVariable long id) {
        albumService.addTrackInAlbum(trackDto, id);
    }
}
