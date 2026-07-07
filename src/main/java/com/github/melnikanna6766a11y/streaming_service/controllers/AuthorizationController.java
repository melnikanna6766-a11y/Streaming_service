package com.github.melnikanna6766a11y.streaming_service.controllers;

import com.github.melnikanna6766a11y.streaming_service.entity.CountryCode;
import com.github.melnikanna6766a11y.streaming_service.entity.Profile;
import com.github.melnikanna6766a11y.streaming_service.services.ProfileService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
@AllArgsConstructor
public class AuthorizationController {

    private final ProfileService profileService;
    private final AuthenticationManager authenticationManager;

    @PostMapping("/signin")
    public void signInProfile(@RequestParam String userName, @RequestParam String password) {
        Authentication authenticationRequest = UsernamePasswordAuthenticationToken
                .unauthenticated(userName, password);
        Authentication authenticationResponse = this.authenticationManager.authenticate(authenticationRequest);
    }

    @PostMapping("/signup")
    public void createProfile(@RequestParam String userName, @RequestParam String password, @RequestParam String countryCode) {
        if (!profileService.haveProfile(userName)) {
            Profile profile = new Profile();
            profile.setUserName(userName);
            profile.setPassword(password);
            profileService.addProfile(profile, 2, countryCode);
        }
    }

    @PostMapping("/signupArtist")
    public void signupArtist(@RequestParam String userName, @RequestParam String password, @RequestParam String countryCode) {
        if (!profileService.haveProfile(userName)) {
            Profile profile = new Profile();
            profile.setUserName(userName);
            profile.setPassword(password);
            profileService.addProfile(profile, 3, countryCode);
        }
    }

}
