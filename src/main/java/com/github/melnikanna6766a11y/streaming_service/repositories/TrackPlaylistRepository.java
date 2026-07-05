package com.github.melnikanna6766a11y.streaming_service.repositories;

import com.github.melnikanna6766a11y.streaming_service.entity.TrackPlaylist;
import com.github.melnikanna6766a11y.streaming_service.entity.TrackPlaylistId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrackPlaylistRepository extends JpaRepository<TrackPlaylist, TrackPlaylistId> {
    public TrackPlaylist findByTrackIdAndPlaylistId(long trackId, long playlistId);
}
