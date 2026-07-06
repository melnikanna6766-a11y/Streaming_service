package com.github.melnikanna6766a11y.streaming_service.controllers;

import com.github.melnikanna6766a11y.streaming_service.dto.FollowingResponse;
import com.github.melnikanna6766a11y.streaming_service.dto.ProfileDto;
import com.github.melnikanna6766a11y.streaming_service.dto.ProfileResponse;
import com.github.melnikanna6766a11y.streaming_service.dto.SubscriptionPlanResponse;
import com.github.melnikanna6766a11y.streaming_service.mappers.ProfileMapper;
import com.github.melnikanna6766a11y.streaming_service.mappers.SubscriptionMapper;
import com.github.melnikanna6766a11y.streaming_service.services.ProfileService;
import com.github.melnikanna6766a11y.streaming_service.services.SubscriptionService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Set;

@RestController
@RequestMapping("/streaming_service/user")
public class ProfileController {

    private final ProfileService profileService;
    private final ProfileMapper profileMapper;

    public ProfileController(ProfileService profileService, ProfileMapper profileMapper) {
        this.profileService = profileService;
        this.profileMapper = profileMapper;
    }

    @GetMapping("/{id}")
    public ProfileResponse getProfile(@PathVariable long id) {
        return profileMapper.toProfileResponse(profileService.getProfileById(id));
    }

    @GetMapping("/{id}/following")
    public Set<FollowingResponse> getFollowing(@PathVariable long id) {
        return profileMapper.toFollowingResponseSet(profileService.getFollowings(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProfile(@PathVariable long id) {
        profileService.deleteProfile(id);
        return ResponseEntity.ok("ok");
    }

    @PostMapping("/{id}")
    public ResponseEntity<String> editProfile(@PathVariable long id, @RequestBody ProfileDto profileDto) {
        profileService.saveProfile(id, profileDto);
        return ResponseEntity.ok("ok");
    }
}
