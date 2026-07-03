package com.github.melnikanna6766a11y.streaming_service.services;

import com.github.melnikanna6766a11y.streaming_service.entity.Profile;
import com.github.melnikanna6766a11y.streaming_service.entity.Role;
import com.github.melnikanna6766a11y.streaming_service.repositories.ProfileRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomDetailsService implements UserDetailsService {

    private final ProfileRepository profileRepository;

    public CustomDetailsService(ProfileRepository profileRepository) {
        this.profileRepository = profileRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Profile profile = profileRepository.findByUserName(username);
        List<GrantedAuthority> authorities = new ArrayList<>();
        Role role = profileRepository.findByUserName(username).getRole();
        authorities.add(new SimpleGrantedAuthority("ROLE_" + role.getRole().toUpperCase()));
        return new org.springframework.security.core.userdetails.User(
                profile.getUserName(),
                profile.getPassword(),
                authorities
        );
    }
}
