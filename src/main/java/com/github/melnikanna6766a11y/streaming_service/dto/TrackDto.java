package com.github.melnikanna6766a11y.streaming_service.dto;

import java.util.Set;

public record TrackDto(
        long id,
        String trackName,
        byte[] track,
        AlbumDto album,
        Set<Long> genres,
        long listens) {
}
