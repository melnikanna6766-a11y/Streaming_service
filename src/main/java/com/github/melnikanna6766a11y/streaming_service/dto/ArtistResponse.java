package com.github.melnikanna6766a11y.streaming_service.dto;

import java.util.Set;

public record ArtistResponse(ArtistDto artistDto, Set<TrackDto> tracks) {
}
