package com.github.melnikanna6766a11y.streaming_service.dto;

import com.github.melnikanna6766a11y.streaming_service.entity.Profile;

import java.util.Set;

public record AlbumDto(
        long id,
        String albumName,
        Set<ProfileDto>artists) {
}
