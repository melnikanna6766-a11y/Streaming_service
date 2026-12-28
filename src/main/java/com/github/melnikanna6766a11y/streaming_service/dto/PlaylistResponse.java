package com.github.melnikanna6766a11y.streaming_service.dto;

import com.github.melnikanna6766a11y.streaming_service.entity.TrackPlaylist;

import java.util.Set;

public record PlaylistResponse(
        long id,
        String playlistName,
        Set<TrackPlaylistDto> tracks) {
}
