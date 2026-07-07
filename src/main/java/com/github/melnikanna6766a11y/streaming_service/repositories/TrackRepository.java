package com.github.melnikanna6766a11y.streaming_service.repositories;

import com.github.melnikanna6766a11y.streaming_service.entity.Track;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Set;

public interface TrackRepository extends JpaRepository<Track, Long> {

    @Query("select t.id, t.track_name, t.album_id, t.track, t.listens from Tracks t order by t.listens desc limit 10")
    public Set<Track> findPopularTracksOfArtist(long id);
}
