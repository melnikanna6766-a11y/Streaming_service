package com.github.melnikanna6766a11y.streaming_service.controllers;

import com.github.melnikanna6766a11y.streaming_service.dto.AlbumRequest;
import com.github.melnikanna6766a11y.streaming_service.dto.AlbumResponse;
import com.github.melnikanna6766a11y.streaming_service.dto.TrackDto;
import com.github.melnikanna6766a11y.streaming_service.dto.TrackRequest;
import com.github.melnikanna6766a11y.streaming_service.services.AlbumService;
import jakarta.annotation.security.RolesAllowed;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/album")
@AllArgsConstructor
public class AlbumController {
    private final AlbumService albumService;

    @GetMapping("/{id}")
    public AlbumResponse getAlbum(@PathVariable long id) {
        return albumService.getAlbumById(id);
    }

    @RolesAllowed("ARTIST")
    @PatchMapping("/{id}")
    public long editAlbum(@PathVariable long id, @RequestBody AlbumRequest album) {
        return albumService.editAlbum(id, album);
    }

    @RolesAllowed("ARTIST")
    @PostMapping
    public String createAlbum(@RequestBody AlbumRequest album) {
        return albumService.createAlbum(album);
    }

    @RolesAllowed("ARTIST")
    @PostMapping("/{id}")
    public long addTrackInAlbum(@RequestBody TrackRequest trackRequest, @PathVariable long id) {
        return albumService.addTrackInAlbum(trackRequest, id);
    }
}
