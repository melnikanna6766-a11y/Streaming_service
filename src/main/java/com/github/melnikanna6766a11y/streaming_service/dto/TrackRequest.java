package com.github.melnikanna6766a11y.streaming_service.dto;

import java.util.Set;

public record TrackRequest(
        String trackName,
        byte[] track,
        Set<String> genres
) {
}
