package com.github.melnikanna6766a11y.streaming_service.controllers;

import com.github.melnikanna6766a11y.streaming_service.dto.ProfileDto;
import com.github.melnikanna6766a11y.streaming_service.entity.Profile;
import com.github.melnikanna6766a11y.streaming_service.services.JwtService;
import com.github.melnikanna6766a11y.streaming_service.services.ProfileService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
public class AuthController {

    private final ProfileService profileService;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private List<GrantedAuthority>  grantedAuthorities;

    @GetMapping("/signin")
    public ResponseEntity<?> signInProfile(
            @RequestParam String userName,
            @RequestParam String password,
            HttpServletResponse response
    ) {
        Authentication authenticationRequest = UsernamePasswordAuthenticationToken.authenticated(userName, password, grantedAuthorities);
        Authentication authenticationResponse = authenticationManager.authenticate(authenticationRequest);
//        Cookie cookie = new Cookie("token",  jwtService.generateToken(userName));
//        cookie.setPath("/");
//        cookie.setHttpOnly(true);
//        response.addCookie(cookie);
        response.setHeader("Authorization", "Bearer " + jwtService.generateToken(userName));
        return new ResponseEntity<>(authenticationResponse.getName(), HttpStatus.OK);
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
