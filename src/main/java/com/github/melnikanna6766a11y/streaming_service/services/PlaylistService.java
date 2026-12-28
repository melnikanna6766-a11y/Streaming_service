package com.github.melnikanna6766a11y.streaming_service.services;

import com.github.melnikanna6766a11y.streaming_service.dto.PlaylistResponse;
import com.github.melnikanna6766a11y.streaming_service.dto.TrackPlaylistDto;
import com.github.melnikanna6766a11y.streaming_service.entity.Playlist;
import com.github.melnikanna6766a11y.streaming_service.entity.Profile;
import com.github.melnikanna6766a11y.streaming_service.entity.TrackPlaylist;
import com.github.melnikanna6766a11y.streaming_service.exception.NoFoundIdException;
import com.github.melnikanna6766a11y.streaming_service.mappers.PlaylistMapper;
import com.github.melnikanna6766a11y.streaming_service.repositories.PlaylistRepository;
import com.github.melnikanna6766a11y.streaming_service.repositories.ProfileRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.Set;

@Service
@AllArgsConstructor
public class PlaylistService {
    private final PlaylistRepository playlistRepository;
    private final ProfileRepository profileRepository;
    private final PlaylistMapper playlistMapper;

    public PlaylistResponse getPlaylistById(long id) {
        Playlist playlist = playlistRepository.findPlaylistById(id).orElseThrow(NoFoundIdException::new);
        PlaylistResponse playlistResponse = playlistMapper.toPlaylistResponse(playlist);
        for (TrackPlaylist trackPlaylist: playlist.getTracks()) {
            playlistResponse.tracks().add(
                    new TrackPlaylistDto(
                            trackPlaylist.getId(),
                            trackPlaylist.getTrack().getId(),
                            trackPlaylist.getPlaylist().getId(),
                            trackPlaylist.getDateAdded()
                    )
            );
        }
        return playlistResponse;
    }

    @Transactional
    public void savePlaylist(long playlistId, String userName) {
        Profile profile = profileRepository.findByUserName(userName);
        profile.getPlaylists().add(playlistRepository.findById(playlistId).orElseThrow(NoFoundIdException::new));
        profileRepository.save(profile);
    }

    @Transactional
    public void deletePlaylist(long playlistId, String userName) {
        Profile profile = profileRepository.findByUserName(userName);
        profile.getPlaylists().remove(playlistRepository.findById(playlistId).orElseThrow(NoFoundIdException::new));
        profileRepository.save(profile);
    }

    public Long createPlaylist(String playlistName, UserDetails userDetails) {
        Playlist playlist = new Playlist();
        Set<Profile> users = new HashSet<>();
        playlist.setPlaylistName(playlistName);
        Profile profile = profileRepository.findByUserName(userDetails.getUsername());
        users.add(profile);
        playlist.setUsers(users);
        profile.getPlaylists().add(playlist);
        long id = playlistRepository.save(playlist).getId();
        profileRepository.save(profile);
        return id;
    }
}
