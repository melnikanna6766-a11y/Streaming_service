package com.github.melnikanna6766a11y.streaming_service.dto;

import com.github.melnikanna6766a11y.streaming_service.entity.Label;

import java.time.LocalDate;
import java.util.Set;

public record AlbumRequest(
        String albumName,
        LocalDate releaseDate,
        String albumType,
        Set<String> labels
) {
}
