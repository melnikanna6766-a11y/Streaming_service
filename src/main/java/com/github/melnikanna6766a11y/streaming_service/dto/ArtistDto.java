package com.github.melnikanna6766a11y.streaming_service.dto;

import java.util.Set;

public record ArtistDto(
        long id,
        String userName,
        String profilePhoto,
        int followersCount,
        Set<AlbumDto> albums) {
}
