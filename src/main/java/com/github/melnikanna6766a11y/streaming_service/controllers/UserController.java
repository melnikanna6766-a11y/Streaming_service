package com.github.melnikanna6766a11y.streaming_service.controllers;

import com.github.melnikanna6766a11y.streaming_service.dto.ArtistDto;
import com.github.melnikanna6766a11y.streaming_service.dto.UserResponse;
import com.github.melnikanna6766a11y.streaming_service.entity.Profile;
import com.github.melnikanna6766a11y.streaming_service.mappers.ProfileMapper;
import com.github.melnikanna6766a11y.streaming_service.services.ProfileService;
import com.github.melnikanna6766a11y.streaming_service.services.TrackService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/streaming_service/user")
public class UserController {
    private final ProfileService profileService;
    private final ProfileMapper profileMapper;
    private final TrackService trackService;

    public UserController(ProfileService profileService, ProfileMapper profileMapper, TrackService trackService) {
        this.profileService = profileService;
        this.profileMapper = profileMapper;
        this.trackService = trackService;
    }

    @GetMapping("/{id}")
    public UserResponse getUser(@PathVariable long id) {
        Profile profile = profileService.getProfileById(id);
        ArtistDto artistDto = profileMapper.toArtistDto(profile);
        if (profile.getRole().getRole().equals("ARTIST")) {
            return new UserResponse(artistDto, trackService.getMostPopularTracksOfArtist(id));
        } else {
            return new UserResponse(artistDto, null);
        }
    }

    @PostMapping("/{id}")
    public ResponseEntity<String> follow(@PathVariable long id, @AuthenticationPrincipal UserDetails userDetails) {
        profileService.saveFollow(id, userDetails.getUsername());
        return ResponseEntity.ok("ok");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> unfollow(@PathVariable long id, @AuthenticationPrincipal UserDetails userDetails) {
        profileService.deleteFollow(id, userDetails.getUsername());
        return ResponseEntity.ok("ok");
    }
}
