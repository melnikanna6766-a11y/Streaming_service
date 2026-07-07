package com.github.melnikanna6766a11y.streaming_service.controllers;

import com.github.melnikanna6766a11y.streaming_service.dto.TrackDto;
import com.github.melnikanna6766a11y.streaming_service.mappers.TrackMapper;
import com.github.melnikanna6766a11y.streaming_service.services.TrackService;
import lombok.AllArgsConstructor;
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
@RequestMapping("/track")
@AllArgsConstructor
public class TrackController {
    private final TrackService trackService;
    private final TrackMapper trackMapper;

    @GetMapping("/{id}")
    public TrackDto playTrack(@PathVariable long id) {
        return trackMapper.toTrackDto(trackService.getTrack(id));
    }

    @PostMapping("/{id}")
    public void saveTrackInPlaylist(@PathVariable long id, @AuthenticationPrincipal UserDetails userDetails, @RequestParam long playlistId) {
        trackService.saveTrack(id, userDetails.getUsername(), playlistId);
    }

    @DeleteMapping("/{id}")
    public void deleteTrackFromPlaylist(@PathVariable long id, @AuthenticationPrincipal UserDetails userDetails, @RequestParam long playlistId) {
        trackService.deleteTrack(id, userDetails.getUsername(), playlistId);
    }
}
