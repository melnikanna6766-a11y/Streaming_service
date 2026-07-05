package com.github.melnikanna6766a11y.streaming_service.services;

import com.github.melnikanna6766a11y.streaming_service.dto.TrackDto;
import com.github.melnikanna6766a11y.streaming_service.entity.Playlist;
import com.github.melnikanna6766a11y.streaming_service.entity.Profile;
import com.github.melnikanna6766a11y.streaming_service.entity.Track;
import com.github.melnikanna6766a11y.streaming_service.entity.TrackPlaylist;
import com.github.melnikanna6766a11y.streaming_service.repositories.PlaylistRepository;
import com.github.melnikanna6766a11y.streaming_service.repositories.ProfileRepository;
import com.github.melnikanna6766a11y.streaming_service.repositories.TrackPlaylistRepository;
import com.github.melnikanna6766a11y.streaming_service.repositories.TrackRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.Set;

@Service
public class TrackService {
    private final TrackRepository trackRepository;
    private final ProfileRepository profileRepository;
    private final PlaylistRepository playlistRepository;
    private final TrackPlaylistRepository trackPlaylistRepository;

    public TrackService(
            TrackRepository trackRepository,
            ProfileRepository profileRepository,
            PlaylistRepository playlistRepository,
            TrackPlaylistRepository trackPlaylistRepository) {
        this.trackRepository = trackRepository;
        this.profileRepository = profileRepository;
        this.playlistRepository = playlistRepository;
        this.trackPlaylistRepository = trackPlaylistRepository;
    }

    public Set<TrackDto> getMostPopularTracksOfArtist(long id) {
        return null;
    }

    @Transactional
    public void saveTrack(long trackId, String userName, long playlistId) {
        Profile profile = profileRepository.findByUserName(userName);
        Playlist playlist = playlistRepository.findById(playlistId).orElseThrow();
        if (profile.getPlaylists().contains(playlist)) {
            TrackPlaylist trackPlaylist = new TrackPlaylist();
            trackPlaylist.setTrack(trackRepository.findById(trackId).orElseThrow());
            trackPlaylist.setPlaylist(playlist);
            trackPlaylist.setDateAdded(LocalDate.now());
            trackPlaylistRepository.save(trackPlaylist);
        }
    }

    public void deleteTrack(long trackId, String userName, long playlistId) {
        Profile profile = profileRepository.findByUserName(userName);
        Playlist playlist = playlistRepository.findById(playlistId).orElseThrow();
        if (profile.getPlaylists().contains(playlist)) {
            trackPlaylistRepository.delete(trackPlaylistRepository.findByTrackIdAndPlaylistId(trackId, playlistId));
        }
    }

    public Track getTrack(long id) {
        return trackRepository.findById(id).orElseThrow();
    }
}
