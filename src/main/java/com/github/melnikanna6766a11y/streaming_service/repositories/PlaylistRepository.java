package com.github.melnikanna6766a11y.streaming_service.repositories;

import com.github.melnikanna6766a11y.streaming_service.entity.Playlist;
import org.jspecify.annotations.NullMarked;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface PlaylistRepository extends JpaRepository<Playlist, Long> {

    @Query("select p from Playlist p join TrackPlaylist tp on tp.id.playlistId = p.id join Track t on tp.id.trackId = t.id where p.id = :id")
    @EntityGraph("playlist-track")
    Optional<Playlist> findPlaylistById(Long id);
}
