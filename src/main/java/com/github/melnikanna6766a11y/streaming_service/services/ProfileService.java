package com.github.melnikanna6766a11y.streaming_service.services;

import com.github.melnikanna6766a11y.streaming_service.dto.FollowingResponse;
import com.github.melnikanna6766a11y.streaming_service.dto.ProfileDto;
import com.github.melnikanna6766a11y.streaming_service.dto.ProfileResponse;
import com.github.melnikanna6766a11y.streaming_service.dto.UserDto;
import com.github.melnikanna6766a11y.streaming_service.dto.UserResponse;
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

import java.awt.print.Pageable;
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

    public void saveProfile(long id, ProfileDto profileDto) {
        Profile profile = profileRepository.findById(id).orElseThrow(NoFoundIdException::new);
        profile.setUserName(profileDto.userName());
        profile.setProfilePhoto(profileDto.profilePhoto());
        profileRepository.save(profile);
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

    public UserResponse getUserInfo(long id) {
        Profile profile = profileRepository.findById(id).orElseThrow(NoFoundIdException::new);
        UserDto userDto = profileMapper.toArtistDto(profile);
        return new UserResponse(userDto, trackMapper.toTrackDtoList(trackRepository.findPopularTracksOfArtist(id, (Pageable) PageRequest.of(0, 10))));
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
        return profileMapper.toFollowingResponseSet(profileRepository.findFollowingById(id));
    }

    @Transactional
    public void deleteProfile(long id) {
        profileRepository.delete(profileRepository.findById(id).orElseThrow(NoFoundIdException::new));
    }
}
