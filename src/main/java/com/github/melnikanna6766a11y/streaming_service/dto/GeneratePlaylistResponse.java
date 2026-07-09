package com.github.melnikanna6766a11y.streaming_service.dto;

import com.github.melnikanna6766a11y.streaming_service.entity.Track;

import java.util.Set;

public record GeneratePlaylistResponse(
        String playlistName,
        Set<TrackDto> tracks) {
}
