package com.github.melnikanna6766a11y.streaming_service.services;

import com.github.melnikanna6766a11y.streaming_service.dto.ProfileDto;
import com.github.melnikanna6766a11y.streaming_service.entity.Profile;
import com.github.melnikanna6766a11y.streaming_service.repositories.CountryCodeRepository;
import com.github.melnikanna6766a11y.streaming_service.repositories.ProfileRepository;
import com.github.melnikanna6766a11y.streaming_service.repositories.RoleRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
public class ProfileService {
    private final ProfileRepository profileRepository;
    private final RoleRepository roleRepository;
    private final CountryCodeRepository countryCodeRepository;

    public ProfileService(ProfileRepository profileRepository, RoleRepository roleRepository, CountryCodeRepository countryCodeRepository) {
        this.profileRepository = profileRepository;
        this.roleRepository = roleRepository;
        this.countryCodeRepository = countryCodeRepository;
    }

    public void saveProfile(long id, ProfileDto profileDto) {
        Profile profile = profileRepository.findById(id).orElseThrow();
        profile.setUserName(profileDto.userName());
        profile.setProfilePhoto(profileDto.profilePhoto());
        profileRepository.save(profile);
    }

    public Profile getProfileByUserName(String userName) {
        return profileRepository.findByUserName(userName);
    }

    public boolean haveProfile(String userName) {
        return profileRepository.findByUserName(userName) != null;
    }

    public void addProfile(Profile profile, long roleId ,String countryCode) {
        profile.setRole(roleRepository.findById(roleId).orElseThrow());
        profile.setCountryCode(countryCodeRepository.findById(countryCode).orElseThrow());
        profileRepository.save(profile);
    }

    public Profile getProfileById(long id) {
        return profileRepository.findById(id).orElseThrow();
    }

    @Transactional
    public void saveFollow(long artistId, String userName) {
        Profile user = profileRepository.findByUserName(userName);
        user.getFollowing().add(profileRepository.findById(artistId).orElseThrow());
        profileRepository.save(user);
    }

    @Transactional
    public void deleteFollow(long artistId, String userName) {
        Profile user = profileRepository.findByUserName(userName);
        user.getFollowing().remove(profileRepository.findById(artistId).orElseThrow());
        profileRepository.save(user);
    }

    public Set<Profile> getFollowings(long id) {
        return profileRepository.findFollowingById(id);
    }

    @Transactional
    public void deleteProfile(long id) {
        profileRepository.delete(profileRepository.findById(id).orElseThrow());
    }
}
