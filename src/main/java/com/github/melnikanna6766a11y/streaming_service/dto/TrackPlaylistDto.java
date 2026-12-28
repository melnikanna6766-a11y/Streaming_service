package com.github.melnikanna6766a11y.streaming_service.dto;

import com.github.melnikanna6766a11y.streaming_service.entity.TrackPlaylistId;

import java.time.LocalDate;

public record TrackPlaylistDto(
        TrackPlaylistId id,
        Long trackId,
        Long playlistId,
        LocalDate dateAdded
) {
}
