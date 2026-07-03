package com.github.melnikanna6766a11y.streaming_service.services;

import com.github.melnikanna6766a11y.streaming_service.dto.TrackDto;
import com.github.melnikanna6766a11y.streaming_service.entity.Track;
import com.github.melnikanna6766a11y.streaming_service.repositories.PlaylistRepository;
import com.github.melnikanna6766a11y.streaming_service.repositories.ProfileRepository;
import com.github.melnikanna6766a11y.streaming_service.repositories.TrackRepository;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class TrackService {
    private final TrackRepository trackRepository;
    private final ProfileRepository profileRepository;
    private final PlaylistRepository playlistRepository;

    public TrackService(TrackRepository trackRepository, ProfileRepository profileRepository, PlaylistRepository playlistRepository) {
        this.trackRepository = trackRepository;
        this.profileRepository = profileRepository;
        this.playlistRepository = playlistRepository;
    }

    public Set<TrackDto> getMostPopularTracksOfArtist(long id) {
        return null;
    }

    public void saveTrack(long trackId, String userName, long playlistId) {
        trackRepository.findById(trackId);
        profileRepository.findByUserName(userName);
        playlistRepository.findById(playlistId);
    }

    public void deleteTrack(long trackId, String userName, long playlistId) {

    }

    public Track getTrack(long id) {
        return trackRepository.findById(id).orElseThrow();
    }
}
