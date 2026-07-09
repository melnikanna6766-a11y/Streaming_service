package com.github.melnikanna6766a11y.streaming_service.dto;

import com.github.melnikanna6766a11y.streaming_service.entity.Genre;

import java.util.Set;

public record TrackDto(
        long id,
        String trackName,
        byte[] track,
        AlbumDto album,
        Set<GenreDto> genres,
        long listens) {
}
