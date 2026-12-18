package com.github.melnikanna6766a11y.streaming_service.mappers;

import com.github.melnikanna6766a11y.streaming_service.dto.UserDto;
import com.github.melnikanna6766a11y.streaming_service.dto.FollowingResponse;
import com.github.melnikanna6766a11y.streaming_service.dto.ProfileResponse;
import com.github.melnikanna6766a11y.streaming_service.entity.Profile;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;
import java.util.Set;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProfileMapper {
    public ProfileResponse toProfileResponse(Profile profile);

    @Mapping(target = "followersCount", expression = "java(profile.getFollowers().size())")
    public UserDto toArtistDto(Profile profile);

    public Set<FollowingResponse> toFollowingResponseSet(Set<Profile> profiles);
}
