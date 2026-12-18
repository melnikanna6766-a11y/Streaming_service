package com.github.melnikanna6766a11y.streaming_service.services;

import com.github.melnikanna6766a11y.streaming_service.dto.*;
import com.github.melnikanna6766a11y.streaming_service.entity.Profile;
import com.github.melnikanna6766a11y.streaming_service.exception.NoFoundIdException;
import com.github.melnikanna6766a11y.streaming_service.mappers.ProfileMapper;
import com.github.melnikanna6766a11y.streaming_service.mappers.TrackMapper;
import com.github.melnikanna6766a11y.streaming_service.repositories.CountryCodeRepository;
import com.github.melnikanna6766a11y.streaming_service.repositories.ProfileRepository;
import com.github.melnikanna6766a11y.streaming_service.repositories.RoleRepository;
import com.github.melnikanna6766a11y.streaming_service.repositories.TrackRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Set;

@Service
@AllArgsConstructor
public class ProfileService {
    private final ProfileRepository profileRepository;
    private final RoleRepository roleRepository;
    private final CountryCodeRepository countryCodeRepository;
    private final ProfileMapper profileMapper;
    private final TrackRepository trackRepository;
    private final TrackMapper trackMapper;

    public ProfileResponse editProfile(long id, ProfileRequest profileRequest) {
        Profile profile = profileRepository.findById(id).orElseThrow(NoFoundIdException::new);
        profile = profileMapper.updateProfile(profileRequest, profile);
        if (profileRequest.countryCode() != null) {
            profile.setCountryCode(
                    countryCodeRepository.findById(profileRequest.countryCode())
                            .orElseThrow(NoFoundIdException::new)
            );
        }
        return profileMapper.toProfileResponse(profileRepository.save(profile));
    }

    public ProfileDto getProfileByUserName(String userName) {
        Profile profile = profileRepository.findByUserName(userName);
        return new ProfileDto(profile.getId(), profile.getUserName(), profile.getProfilePhoto());
    }

    public boolean haveProfile(String userName) {
        return profileRepository.findByUserName(userName) != null;
    }

    public ProfileDto addProfile(Profile profile, long roleId ,String countryCode) {
        profile.setRole(roleRepository.findById(roleId).orElseThrow(NoFoundIdException::new));
        profile.setCountryCode(countryCodeRepository.findById(countryCode).orElseThrow(NoFoundIdException::new));
        Profile profileSaved = profileRepository.save(profile);
        return new ProfileDto(profileSaved.getId(), profileSaved.getUserName(), profileSaved.getProfilePhoto());
    }

    public ProfileResponse getProfileById(long id) {
        return profileMapper.toProfileResponse(profileRepository.findById(id).orElseThrow(NoFoundIdException::new));
    }

    public UserResponse getUserInfo(long id, int page, int size) {
        Profile profile = profileRepository.findById(id).orElseThrow(NoFoundIdException::new);
        UserDto userDto = profileMapper.toArtistDto(profile);
        return new UserResponse(userDto, trackMapper.toTrackDtoLPage(trackRepository.findPopularTracksOfArtist(profile, PageRequest.of(page, size))));
    }

    @Transactional
    public void saveFollow(long artistId, String userName) {
        Profile user = profileRepository.findByUserName(userName);
        Profile artist = profileRepository.findById(artistId).orElseThrow(NoFoundIdException::new);
        user.getFollowing().add(artist);
        artist.getFollowers().add(user);
        profileRepository.save(user);
        profileRepository.save(artist);
    }

    @Transactional
    public void deleteFollow(long artistId, String userName) {
        Profile user = profileRepository.findByUserName(userName);
        user.getFollowing().remove(profileRepository.findById(artistId).orElseThrow(NoFoundIdException::new));
        profileRepository.save(user);
    }

    public Set<FollowingResponse> getFollowings(long id) {
        return profileMapper.toFollowingResponseSet(profileRepository.findFollowing(id));
    }

    @Transactional
    public void deleteProfile(long id) {
        profileRepository.delete(profileRepository.findById(id).orElseThrow(NoFoundIdException::new));
    }
}
