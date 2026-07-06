package com.github.melnikanna6766a11y.streaming_service.dto;

import com.github.melnikanna6766a11y.streaming_service.entity.AlbumType;
import com.github.melnikanna6766a11y.streaming_service.entity.Label;

import java.time.LocalDate;
import java.util.Set;

public record AlbumResponse(
        long id,
        String albumName,
        LocalDate releaseDate,
        AlbumType albumType,
        Set<TrackDto> tracks,
        Set<Label> labels) {
}
