package com.github.melnikanna6766a11y.streaming_service.controllers;

import com.github.melnikanna6766a11y.streaming_service.dto.RecommendationPageResponse;
import com.github.melnikanna6766a11y.streaming_service.entity.Profile;
import com.github.melnikanna6766a11y.streaming_service.mappers.PlaylistMapper;
import com.github.melnikanna6766a11y.streaming_service.services.ProfileService;
import com.github.melnikanna6766a11y.streaming_service.services.RecommendationService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/streaming_service")
public class RecommendationController {

    private final ProfileService profileService;
    private final RecommendationService recommendationService;
    private final PlaylistMapper playlistMapper;

    public RecommendationController(
            ProfileService profileService,
            RecommendationService recommendationService,
            PlaylistMapper playlistMapper
    ) {
        this.profileService = profileService;
        this.recommendationService = recommendationService;
        this.playlistMapper = playlistMapper;
    }

    @RequestMapping("/recommendation")
    public RecommendationPageResponse homePage(@AuthenticationPrincipal UserDetails userDetails) {
        Profile profile = profileService.getProfileByUserName(userDetails.getUsername());
        return new RecommendationPageResponse(
                playlistMapper.toProfilePlaylistDto(profile.getPlaylists()),
                recommendationService.getPlaylistsByArtists(profile.getId()),
                recommendationService.getPlaylistsByGenres(profile.getId()),
                recommendationService.getAlbums(profile.getId())
        );
    }
}
