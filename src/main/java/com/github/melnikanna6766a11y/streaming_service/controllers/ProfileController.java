package com.github.melnikanna6766a11y.streaming_service.controllers;

import com.github.melnikanna6766a11y.streaming_service.dto.FollowingResponse;
import com.github.melnikanna6766a11y.streaming_service.dto.ProfileRequest;
import com.github.melnikanna6766a11y.streaming_service.dto.ProfileResponse;
import com.github.melnikanna6766a11y.streaming_service.services.ProfileService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/user")
@AllArgsConstructor
public class ProfileController {

    private final ProfileService profileService;

    @GetMapping("/{id}")
    public ProfileResponse getProfile(@PathVariable long id) {
        return profileService.getProfileById(id);
    }

    @GetMapping("/{id}/following")
    public Set<FollowingResponse> getFollowing(@PathVariable long id) {
        return profileService.getFollowings(id);
    }

    @DeleteMapping("/{id}")
    public void deleteProfile(@PathVariable long id) {
        profileService.deleteProfile(id);
    }

    @PatchMapping("/{id}")
    public ProfileResponse editProfile(@PathVariable long id, @RequestBody ProfileRequest profileRequest) {
        return profileService.editProfile(id, profileRequest);
    }
}
