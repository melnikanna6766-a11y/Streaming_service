package com.github.melnikanna6766a11y.streaming_service.dto;

import java.util.Set;

public record ProfileResponse(
        long id,
        String userName,
        String profilePhoto,
        Set<ProfileDto> followers,
        Set<ProfileDto> following,
        Set<ProfilePlaylistDto> playlists) {
}
