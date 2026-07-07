package com.github.melnikanna6766a11y.streaming_service.controllers;

import com.github.melnikanna6766a11y.streaming_service.dto.UserDto;
import com.github.melnikanna6766a11y.streaming_service.dto.UserResponse;
import com.github.melnikanna6766a11y.streaming_service.entity.Profile;
import com.github.melnikanna6766a11y.streaming_service.mappers.ProfileMapper;
import com.github.melnikanna6766a11y.streaming_service.services.ProfileService;
import com.github.melnikanna6766a11y.streaming_service.services.TrackService;
import lombok.AllArgsConstructor;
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
@AllArgsConstructor
public class UserController {
    private final ProfileService profileService;
    private final ProfileMapper profileMapper;
    private final TrackService trackService;

    @GetMapping("/{id}")
    public UserResponse getUser(@PathVariable long id) {
        Profile profile = profileService.getProfileById(id);
        UserDto userDto = profileMapper.toArtistDto(profile);
        if (profile.getRole().getRole().equals("ARTIST")) {
            return new UserResponse(userDto, trackService.getPopularTracksOfArtist(id));
        } else {
            return new UserResponse(userDto, null);
        }
    }

    @PostMapping("/{id}")
    public void follow(@PathVariable long id, @AuthenticationPrincipal UserDetails userDetails) {
        profileService.saveFollow(id, userDetails.getUsername());
    }

    @DeleteMapping("/{id}")
    public void unfollow(@PathVariable long id, @AuthenticationPrincipal UserDetails userDetails) {
        profileService.deleteFollow(id, userDetails.getUsername());
    }
}
