package com.github.melnikanna6766a11y.streaming_service.controllers;

import com.github.melnikanna6766a11y.streaming_service.dto.AlbumRequest;
import com.github.melnikanna6766a11y.streaming_service.dto.AlbumResponse;
import com.github.melnikanna6766a11y.streaming_service.dto.TrackDto;
import com.github.melnikanna6766a11y.streaming_service.dto.TrackRequest;
import com.github.melnikanna6766a11y.streaming_service.exception.NoFoundIdException;
import com.github.melnikanna6766a11y.streaming_service.services.AlbumService;
import jakarta.annotation.security.RolesAllowed;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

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
    public Long editAlbum(@PathVariable long id, @RequestBody AlbumRequest album) {
        return albumService.editAlbum(id, album);
    }

    @RolesAllowed("ARTIST")
    @PostMapping
    public Long createAlbum(@RequestBody AlbumRequest album) {
        return albumService.createAlbum(album);
    }

    @RolesAllowed("ARTIST")
    @PostMapping("/{id}")
    public ResponseEntity<?> addTrackInAlbum(
            @PathVariable long id,
            @RequestParam long trackId,
            @AuthenticationPrincipal UserDetails userDetails
    ) {
        long result = albumService.addTrackInAlbum(id, trackId, userDetails);
        if (result == 0) {
            return new ResponseEntity<>(new NoFoundIdException(), HttpStatus.FORBIDDEN);
        } else {
            return new ResponseEntity<>(result, HttpStatus.OK);
        }
    }
}
