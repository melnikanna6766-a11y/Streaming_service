package com.github.melnikanna6766a11y.streaming_service.dto;

public record TrackDto(long id, String trackName, byte[] track, AlbumDto album) {
}
