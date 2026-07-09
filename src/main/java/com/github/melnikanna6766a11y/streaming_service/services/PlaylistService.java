package com.github.melnikanna6766a11y.streaming_service.services;

import com.github.melnikanna6766a11y.streaming_service.dto.PlaylistResponse;
import com.github.melnikanna6766a11y.streaming_service.entity.Profile;
import com.github.melnikanna6766a11y.streaming_service.exception.NoFoundIdException;
import com.github.melnikanna6766a11y.streaming_service.mappers.PlaylistMapper;
import com.github.melnikanna6766a11y.streaming_service.repositories.PlaylistRepository;
import com.github.melnikanna6766a11y.streaming_service.repositories.ProfileRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class PlaylistService {
    private final PlaylistRepository playlistRepository;
    private final ProfileRepository profileRepository;
    private final PlaylistMapper playlistMapper;

    public PlaylistResponse getPlaylistById(long id) {
        return playlistMapper.toPlaylistResponse(playlistRepository.findById(id).orElseThrow(NoFoundIdException::new));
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
}
