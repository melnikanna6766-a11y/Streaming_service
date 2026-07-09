package com.github.melnikanna6766a11y.streaming_service.services;

import com.github.melnikanna6766a11y.streaming_service.dto.TrackDto;
import com.github.melnikanna6766a11y.streaming_service.entity.Playlist;
import com.github.melnikanna6766a11y.streaming_service.entity.Profile;
import com.github.melnikanna6766a11y.streaming_service.entity.TrackPlaylist;
import com.github.melnikanna6766a11y.streaming_service.exception.NoFoundIdException;
import com.github.melnikanna6766a11y.streaming_service.mappers.TrackMapper;
import com.github.melnikanna6766a11y.streaming_service.repositories.PlaylistRepository;
import com.github.melnikanna6766a11y.streaming_service.repositories.ProfileRepository;
import com.github.melnikanna6766a11y.streaming_service.repositories.TrackPlaylistRepository;
import com.github.melnikanna6766a11y.streaming_service.repositories.TrackRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.awt.print.Pageable;
import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class TrackService {
    private final TrackRepository trackRepository;
    private final ProfileRepository profileRepository;
    private final PlaylistRepository playlistRepository;
    private final TrackPlaylistRepository trackPlaylistRepository;
    private final TrackMapper trackMapper;

    public List<TrackDto> getPopularTracksOfArtist(long id) {
        return trackMapper.toTrackDtoList(trackRepository.findPopularTracksOfArtist(id, (Pageable) PageRequest.of(0, 10)));
    }

    @Transactional
    public void saveTrack(long trackId, String userName, long playlistId) {
        Profile profile = profileRepository.findByUserName(userName);
        Playlist playlist = playlistRepository.findById(playlistId).orElseThrow(NoFoundIdException::new);
        if (profile.getPlaylists().contains(playlist)) {
            TrackPlaylist trackPlaylist = new TrackPlaylist();
            trackPlaylist.setTrack(trackRepository.findById(trackId).orElseThrow(NoFoundIdException::new));
            trackPlaylist.setPlaylist(playlist);
            trackPlaylist.setDateAdded(LocalDate.now());
            trackPlaylistRepository.save(trackPlaylist);
        }
    }

    public void deleteTrack(long trackId, String userName, long playlistId) {
        Profile profile = profileRepository.findByUserName(userName);
        Playlist playlist = playlistRepository.findById(playlistId).orElseThrow(NoFoundIdException::new);
        if (profile.getPlaylists().contains(playlist)) {
            trackPlaylistRepository.delete(trackPlaylistRepository.findByTrackIdAndPlaylistId(trackId, playlistId));
        }
    }

    public TrackDto getTrack(long id) {
        return trackMapper.toTrackDto(trackRepository.findById(id).orElseThrow(NoFoundIdException::new));
    }
}
