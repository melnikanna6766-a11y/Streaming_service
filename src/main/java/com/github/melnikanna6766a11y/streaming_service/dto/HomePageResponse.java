package com.github.melnikanna6766a11y.streaming_service.dto;

import java.util.Set;

public record HomePageResponse(Set<ProfilePlaylistDto> playlists, Set<PlaylistDto> recommendedByArtists, Set<PlaylistDto> recommendedByGenres, Set<AlbumDto> albums) {
}
