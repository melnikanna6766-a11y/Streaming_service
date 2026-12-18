package com.github.melnikanna6766a11y.streaming_service.mappers;

import com.github.melnikanna6766a11y.streaming_service.dto.ProfileRequest;
import com.github.melnikanna6766a11y.streaming_service.dto.UserDto;
import com.github.melnikanna6766a11y.streaming_service.dto.FollowingResponse;
import com.github.melnikanna6766a11y.streaming_service.dto.ProfileResponse;
import com.github.melnikanna6766a11y.streaming_service.entity.Profile;
import org.mapstruct.*;

import java.util.Set;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProfileMapper {
    public ProfileResponse toProfileResponse(Profile profile);

    @Mapping(target = "followersCount", expression = "java(profile.getFollowers().size())")
    public UserDto toArtistDto(Profile profile);

    public Set<FollowingResponse> toFollowingResponseSet(Set<Profile> profiles);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "countryCode", ignore = true)
    Profile updateProfile(ProfileRequest profileRequest, @MappingTarget Profile profile);
}
