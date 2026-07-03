package com.github.melnikanna6766a11y.streaming_service.controllers;

import com.github.melnikanna6766a11y.streaming_service.dto.ArtistDto;
import com.github.melnikanna6766a11y.streaming_service.dto.ArtistResponse;
import com.github.melnikanna6766a11y.streaming_service.mappers.ProfileMapper;
import com.github.melnikanna6766a11y.streaming_service.services.ProfileService;
import com.github.melnikanna6766a11y.streaming_service.services.TrackService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/streaming_service/artist")
public class ArtistController {
    private final ProfileService profileService;
    private final ProfileMapper profileMapper;
    private final TrackService trackService;

    public ArtistController(ProfileService profileService, ProfileMapper profileMapper, TrackService trackService) {
        this.profileService = profileService;
        this.profileMapper = profileMapper;
        this.trackService = trackService;
    }

    @GetMapping("/{id}")
    public ArtistResponse getArtist(@PathVariable long id) {
        ArtistDto artistDto = profileMapper.toArtistDto(profileService.getProfileById(id));
        return new ArtistResponse(artistDto, trackService.getMostPopularTracksOfArtist(id));
    }

    @PostMapping("/{id}/follow")
    public void follow(@PathVariable long id, @AuthenticationPrincipal UserDetails userDetails) {
        profileService.saveFollow(id, userDetails.getUsername());
    }

    @DeleteMapping("/{id}/follow")
    public void unfollow(@PathVariable long id, @AuthenticationPrincipal UserDetails userDetails) {
        profileService.deleteFollow(id, userDetails.getUsername());
    }
}
