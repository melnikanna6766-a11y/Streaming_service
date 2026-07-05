package com.github.melnikanna6766a11y.streaming_service.controllers;

import com.github.melnikanna6766a11y.streaming_service.dto.GeneratePlaylistResponse;
import com.github.melnikanna6766a11y.streaming_service.dto.PlaylistDto;
import com.github.melnikanna6766a11y.streaming_service.dto.PlaylistResponse;
import com.github.melnikanna6766a11y.streaming_service.mappers.PlaylistMapper;
import com.github.melnikanna6766a11y.streaming_service.services.PlaylistService;
import com.github.melnikanna6766a11y.streaming_service.services.RecommendationService;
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

import java.util.Set;

@RestController
@RequestMapping("/streaming_service/playlist")
public class
PlaylistController {

    private final PlaylistService playlistService;
    private final PlaylistMapper playlistMapper;
    private final RecommendationService recommendationService;

    public PlaylistController(
            PlaylistService playlistService,
            PlaylistMapper playlistMapper,
            RecommendationService recommendationService
            ) {
        this.playlistService = playlistService;
        this.playlistMapper = playlistMapper;
        this.recommendationService = recommendationService;
    }

    @GetMapping("/{id}")
    public PlaylistResponse getPlaylistTracks(@PathVariable("id") long playlistId) {
        return playlistMapper.toPlaylistResponse(playlistService.getPlaylistById(playlistId));
    }

    @GetMapping("/mix")
    public GeneratePlaylistResponse getGeneratedPlaylist(
            @RequestParam("type") String type,
            @RequestBody PlaylistDto playlist,
            @AuthenticationPrincipal UserDetails userDetails) {
        return recommendationService.generatePlaylist(type, playlist, userDetails.getUsername());
    }

    @PostMapping("/{id}")
    public ResponseEntity<String> savePlaylist(@PathVariable long id, @AuthenticationPrincipal UserDetails userDetails) {
        playlistService.savePlaylist(id, userDetails.getUsername());
        return ResponseEntity.ok("ok");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePlaylist(@PathVariable long id, @AuthenticationPrincipal UserDetails userDetails) {
        playlistService.deletePlaylist(id, userDetails.getUsername());
        return ResponseEntity.ok("ok");
    }
}
