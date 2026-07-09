package com.github.melnikanna6766a11y.streaming_service.dto;

import java.util.List;
import java.util.Set;

public record RecommendationPageResponse(
        Set<ProfilePlaylistDto> playlists,
        Set<PlaylistDto> recommendedByArtists,
        List<PlaylistDto> recommendedByGenres,
        Set<AlbumDto> albums) {
}
