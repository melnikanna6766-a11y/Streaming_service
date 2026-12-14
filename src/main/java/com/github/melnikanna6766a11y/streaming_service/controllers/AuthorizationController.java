package com.github.melnikanna6766a11y.streaming_service.controllers;

import com.github.melnikanna6766a11y.streaming_service.dto.ProfileDto;
import com.github.melnikanna6766a11y.streaming_service.entity.Profile;
import com.github.melnikanna6766a11y.streaming_service.services.ProfileService;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class AuthorizationController {

    private final ProfileService profileService;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;

    @PostMapping("/signin")
    public void signInProfile(@RequestParam String userName, @RequestParam String password) {
        Authentication authenticationRequest = UsernamePasswordAuthenticationToken
                .unauthenticated(userName, password);
        Authentication authenticationResponse = this.authenticationManager.authenticate(authenticationRequest);
    }

    @PostMapping("/signup")
    public ProfileDto signupProfile(@RequestParam String userName, @RequestParam String password, @RequestParam String countryCode) {
        return createProfile(2, userName, countryCode, password);
    }

    @PostMapping("/signupArtist")
    public ProfileDto signupArtist(@RequestParam String userName, @RequestParam String password, @RequestParam String countryCode) {
        return createProfile(3, userName, countryCode, password);
    }

    private ProfileDto createProfile(int role, String userName, String countryCode, String password) {
        if (!profileService.haveProfile(userName)) {
            Profile profile = new Profile();
            profile.setUserName(userName);
            profile.setPassword(passwordEncoder.encode(password));
            return profileService.addProfile(profile, role, countryCode);
        }
        return profileService.getProfileByUserName(userName);
    }
}
