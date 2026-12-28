package com.github.melnikanna6766a11y.streaming_service.controllers;

import com.github.melnikanna6766a11y.streaming_service.dto.TrackDto;
import com.github.melnikanna6766a11y.streaming_service.services.TrackService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Set;

@RestController
@RequestMapping("/track")
@AllArgsConstructor
public class TrackController {
    private final TrackService trackService;

    @PostMapping()
    public Long uploadTrack(
            @RequestParam MultipartFile file,
            @RequestParam String trackName,
            @RequestParam Set<String> genres,
            @AuthenticationPrincipal UserDetails userDetails
    ) throws IOException {
        return trackService.saveTrack(file, trackName, genres, userDetails.getUsername());
    }

    @DeleteMapping("/{id}")
    public Long deleteTrack(@PathVariable long id) {
        return trackService.deleteTrack(id);
    }

    @GetMapping("/{id}")
    public TrackDto playTrack(@PathVariable long id) {
        return trackService.getTrack(id);
    }

    @PostMapping("/{playlistId}/{id}")
    public void saveTrackInPlaylist(
            @PathVariable long id,
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable long playlistId
    ) {
        trackService.saveTrackInPlaylist(id, userDetails.getUsername(), playlistId);
    }

    @DeleteMapping("/{playlistId}/{id}")
    public void deleteTrackFromPlaylist(
            @PathVariable long id,
            @AuthenticationPrincipal UserDetails userDetails,
            @PathVariable long playlistId
    ) {
        trackService.deleteTrackFromPlaylist(id, userDetails.getUsername(), playlistId);
    }
}
