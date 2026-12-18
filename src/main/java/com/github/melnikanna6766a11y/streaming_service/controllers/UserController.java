package com.github.melnikanna6766a11y.streaming_service.controllers;

import com.github.melnikanna6766a11y.streaming_service.dto.UserResponse;
import com.github.melnikanna6766a11y.streaming_service.services.ProfileService;
import lombok.AllArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/streaming_service/user")
@AllArgsConstructor
public class UserController {
    private final ProfileService profileService;

    @GetMapping("/{id}")
    public UserResponse getUser(
            @PathVariable long id,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return profileService.getUserInfo(id, page, size);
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
