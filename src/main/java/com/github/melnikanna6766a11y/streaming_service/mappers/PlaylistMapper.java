package com.github.melnikanna6766a11y.streaming_service.mappers;

import com.github.melnikanna6766a11y.streaming_service.dto.PlaylistResponse;
import com.github.melnikanna6766a11y.streaming_service.dto.ProfilePlaylistDto;
import com.github.melnikanna6766a11y.streaming_service.entity.Playlist;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;

import java.util.Set;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface PlaylistMapper {
    public PlaylistResponse toPlaylistResponse(Playlist playlist);
    public Set<ProfilePlaylistDto> toProfilePlaylistDto(Set<Playlist> playlist);
}
