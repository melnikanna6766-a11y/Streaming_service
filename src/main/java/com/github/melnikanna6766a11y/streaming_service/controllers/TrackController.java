package com.github.melnikanna6766a11y.streaming_service.controllers;

import com.github.melnikanna6766a11y.streaming_service.dto.TrackDto;
import com.github.melnikanna6766a11y.streaming_service.mappers.TrackMapper;
import com.github.melnikanna6766a11y.streaming_service.services.TrackService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/streaming_service/track")
public class TrackController {
    private final TrackService trackService;
    private final TrackMapper trackMapper;

    public TrackController(TrackService trackService, TrackMapper trackMapper) {
        this.trackService = trackService;
        this.trackMapper = trackMapper;
    }

    @GetMapping("/{id}")
    public TrackDto playTrack(@PathVariable long id) {
        return trackMapper.toTrackDto(trackService.getTrack(id));
    }

    @PostMapping("/{id}")
    public ResponseEntity<String> saveTrackInPlaylist(@PathVariable long id, @AuthenticationPrincipal UserDetails userDetails, @RequestParam long playlistId) {
        trackService.saveTrack(id, userDetails.getUsername(), playlistId);
        return ResponseEntity.ok("ok");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteTrackFromPlaylist(@PathVariable long id, @AuthenticationPrincipal UserDetails userDetails, @RequestParam long playlistId) {
        trackService.deleteTrack(id, userDetails.getUsername(), playlistId);
        return ResponseEntity.ok("ok");
    }
}
