package com.github.melnikanna6766a11y.streaming_service.repositories;

import com.github.melnikanna6766a11y.streaming_service.entity.Genre;
import com.github.melnikanna6766a11y.streaming_service.entity.Profile;
import com.github.melnikanna6766a11y.streaming_service.entity.Track;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TrackRepository extends JpaRepository<Track, Long> {

    @EntityGraph(attributePaths = {"album"})
    @Query("select t from Track t join t.album a where :profile member of a.artists order by t.listens desc")
    Page<Track> findPopularTracksOfArtist(@Param("profile") Profile profile, Pageable pageable);

    List<Track> findTracksByGenres(Genre genre);

    @Query("select t from Track t join t.album a join a.artists p where p.userName = :artist")
    List<Track> findTracksByArtist(@Param("artist")String artist);
}
