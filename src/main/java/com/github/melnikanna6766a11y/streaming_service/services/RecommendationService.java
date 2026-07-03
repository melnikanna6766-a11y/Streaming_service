package com.github.melnikanna6766a11y.streaming_service.services;

import com.github.melnikanna6766a11y.streaming_service.dto.AlbumDto;
import com.github.melnikanna6766a11y.streaming_service.dto.GeneratePlaylistResponse;
import com.github.melnikanna6766a11y.streaming_service.dto.PlaylistDto;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class RecommendationService {

    public Set<PlaylistDto> getPlaylistsByArtists(long id){
        return null;
    }
    public Set<PlaylistDto> getPlaylistsByGenres(long id){
        return null;
    }
    public Set<AlbumDto> getAlbums(long id){
        return null;
    }

    public GeneratePlaylistResponse generatePlaylist(String type, long targetId, String userName) {
        return null;
    }
}
