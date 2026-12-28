package com.github.melnikanna6766a11y.streaming_service.services;

import com.github.melnikanna6766a11y.streaming_service.dto.TrackDto;
import com.github.melnikanna6766a11y.streaming_service.entity.*;
import com.github.melnikanna6766a11y.streaming_service.exception.NoFoundIdException;
import com.github.melnikanna6766a11y.streaming_service.mappers.TrackMapper;
import com.github.melnikanna6766a11y.streaming_service.repositories.*;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Service
@AllArgsConstructor
public class TrackService {
    private final TrackRepository trackRepository;
    private final ProfileRepository profileRepository;
    private final PlaylistRepository playlistRepository;
    private final TrackPlaylistRepository trackPlaylistRepository;
    private final TrackMapper trackMapper;
    private final GenresRepository genresRepository;

    public Page<TrackDto> getPopularTracksOfArtist(long id) {
        Profile profile = profileRepository.findById(id).orElseThrow(NoFoundIdException::new);
        return trackMapper.toTrackDtoLPage(trackRepository.findPopularTracksOfArtist(profile, PageRequest.of(0, 10)));
    }

    @Transactional
    public void saveTrackInPlaylist(long trackId, String userName, long playlistId) {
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

    public void deleteTrackFromPlaylist(long trackId, String userName, long playlistId) {
        Profile profile = profileRepository.findByUserName(userName);
        Playlist playlist = playlistRepository.findById(playlistId).orElseThrow(NoFoundIdException::new);
        if (profile.getPlaylists().contains(playlist)) {
            trackPlaylistRepository.delete(trackPlaylistRepository.findByTrackIdAndPlaylistId(trackId, playlistId));
        }
    }

    public TrackDto getTrack(long id) {
        return trackMapper.toTrackDto(trackRepository.findById(id).orElseThrow(NoFoundIdException::new));
    }

    public Long saveTrack(MultipartFile file, String trackName, Set<String> genres, String username) throws IOException {
        Track track = new Track();
        Set<Genre> genresResult = new HashSet<>();
        track.setAuthor(username);
        track.setTrackName(trackName);
        track.setTrack(file.getBytes());
        for (String genre: genres){
            genresResult.add(genresRepository.findByGenre(genre).orElseThrow(NoFoundIdException::new));
        }
        track.setGenres(genresResult);
        return trackRepository.save(track).getId();
    }

    public Long deleteTrack(long id) {
        trackRepository.deleteById(id);
        return id;
    }
}
